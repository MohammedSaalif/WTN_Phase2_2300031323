package com.saalif.wtn.realestate.properties;
import com.saalif.wtn.realestate.common.*;
import java.util.*;
import java.nio.file.*;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.*;
import org.springframework.http.*;
@Service
public class PropertyService {
  private final PropertyRepository properties; private final DealRepository deals; private final Events events;
  private final Path uploads;
  public PropertyService(PropertyRepository properties,DealRepository deals,Events events,@Value("${app.upload-dir}") String uploads){
      this.properties=properties;this.deals=deals;this.events=events;this.uploads=Path.of(uploads).toAbsolutePath().normalize();
  }
  public PropertyView detail(long id){return view(find(id));}
  public List<PropertyView> list(Jwt jwt){
     Identity.require(jwt,"AGENT","ADMIN");
     return (Identity.admin(jwt)?properties.findAll():properties.findByAgentIdOrderByIdDesc(Identity.id(jwt))).stream().map(this::view).toList();
  }
  @Transactional public PropertyView create(PropertyInput in,Jwt jwt){
     Identity.require(jwt,"AGENT");Property p=new Property(); p.agentId=Identity.id(jwt); apply(p,in);
     properties.saveAndFlush(p);publish(p);return view(p);
  }
  @Transactional public PropertyView update(long id,PropertyInput in,Jwt jwt){
     Property p=owned(id,jwt); if(!"AVAILABLE".equals(p.status))throw ApiException.conflict("Reopen the listing before changing its terms.");
     apply(p,in);properties.saveAndFlush(p);publish(p);return view(p);
  }
  @Transactional public PropertyView status(long id,String requested,Jwt jwt){
     Property p=owned(id,jwt); String target=upper(requested);
     if(!Set.of("AVAILABLE","SOLD","RENTED").contains(target))throw ApiException.bad("Invalid status");
     if(target.equals("SOLD")&&!p.purpose.equals("SALE")||target.equals("RENTED")&&!p.purpose.equals("RENT"))
        throw ApiException.bad("Status must match listing purpose");
     if(!target.equals(p.status)){
       if(!"AVAILABLE".equals(p.status)&&!"AVAILABLE".equals(target))throw ApiException.conflict("Reopen listing before changing closing status");
       p.status=target;properties.saveAndFlush(p);
       if(!"AVAILABLE".equals(target))deals.save(new DealRecord(p));publish(p);
     }
     return view(p);
  }
  @Transactional public void delete(long id,Jwt jwt){
     Property p=owned(id,jwt);properties.delete(p);properties.flush();
     events.send("property-events",String.valueOf(id),EventMessage.create("PROPERTY_DELETED",List.of(),"",Map.of("id",id)));
     // Keep the local files until a maintenance cleanup; image route verifies the listing exists.
  }
  @Transactional public String upload(long id,MultipartFile file,Jwt jwt){
     Property p=owned(id,jwt);
     if(file.isEmpty()||file.getSize()>5L*1024*1024)throw ApiException.bad("Choose a nonempty image up to 5 MB.");
     Path target=null;
     try {
        byte[] bytes=file.getBytes();String extension=extension(bytes,file.getContentType());
        String filename=UUID.randomUUID()+extension;
        Path directory=uploads.resolve(Long.toString(id));Files.createDirectories(directory);
        target=directory.resolve(filename);
        Files.write(target,bytes,StandardOpenOption.CREATE_NEW);
        p.images.add(filename);properties.saveAndFlush(p);publish(p);return url(id,filename);
     } catch(IOException e){throw ApiException.unavailable("Image storage unavailable.");}
     catch(RuntimeException e){if(target!=null)try{Files.deleteIfExists(target);}catch(IOException ignored){}throw e;}
  }
  public ResponseEntity<Resource> image(long id,String filename){
      Property p=find(id);
      if(!p.images.contains(filename)||!filename.matches("[0-9a-f-]{36}\\.(jpg|png|webp)"))
         throw ApiException.notFound("Image not found");
      Resource resource=new FileSystemResource(uploads.resolve(Long.toString(id)).resolve(filename));
      if(!resource.exists())throw ApiException.notFound("Image not found");
      MediaType type=filename.endsWith(".png")?MediaType.IMAGE_PNG:filename.endsWith(".jpg")?MediaType.IMAGE_JPEG:MediaType.parseMediaType("image/webp");
      return ResponseEntity.ok().header("X-Content-Type-Options","nosniff").contentType(type).body(resource);
  }
  private static String extension(byte[] b,String mime){
      if("image/jpeg".equals(mime)&&b.length>3&&(b[0]&255)==255&&(b[1]&255)==216&&(b[2]&255)==255)return ".jpg";
      if("image/png".equals(mime)&&b.length>8&&(b[0]&255)==137&&b[1]==80&&b[2]==78&&b[3]==71&&b[4]==13&&b[5]==10&&b[6]==26&&b[7]==10)return ".png";
      if("image/webp".equals(mime)&&b.length>12&&b[0]=='R'&&b[1]=='I'&&b[2]=='F'&&b[3]=='F'&&b[8]=='W'&&b[9]=='E'&&b[10]=='B'&&b[11]=='P')return ".webp";
      throw ApiException.bad("Image must be JPEG, PNG or WebP with matching file signature.");
  }
  private Property owned(long id,Jwt jwt){Identity.require(jwt,"AGENT","ADMIN");Property p=find(id);Identity.ownOrAdmin(jwt,p.agentId);return p;}
  private Property find(long id){return properties.findById(id).orElseThrow(()->ApiException.notFound("Property not found"));}
  private static void apply(Property p,PropertyInput i){
      String type=upper(i.type()),purpose=upper(i.purpose());
      if(!Set.of("APARTMENT","HOUSE","PLOT","COMMERCIAL").contains(type)||!Set.of("SALE","RENT").contains(purpose))throw ApiException.bad("Invalid property type or purpose");
      if(Set.of("APARTMENT","HOUSE").contains(type)&&i.bhk()<1)throw ApiException.bad("Residential property requires at least one BHK");
      p.title=i.title().strip();p.description=i.description().strip();p.city=i.city().strip();p.locality=i.locality().strip();p.address=i.address().strip();
      if(!Double.isFinite(i.lat())||!Double.isFinite(i.lng())||i.lat() < -90||i.lat() > 90||i.lng() < -180||i.lng() > 180) throw ApiException.bad("Invalid location coordinates");
       p.lat=i.lat();p.lng=i.lng();p.bhk=i.bhk();p.type=type;p.purpose=purpose;p.price=i.price();
  }
  private void publish(Property p){
      var v=view(p); Map<String,Object> data=new LinkedHashMap<>();
      data.put("id",v.id());data.put("agentId",v.agentId());data.put("title",v.title());data.put("description",v.description());
      data.put("city",v.city());data.put("locality",v.locality());data.put("address",v.address());data.put("lat",v.lat());data.put("lng",v.lng());
      data.put("bhk",v.bhk());data.put("type",v.type());data.put("purpose",v.purpose());data.put("price",v.price());data.put("status",v.status());data.put("images",v.images());
      events.send("property-events",String.valueOf(p.id),EventMessage.create("PROPERTY_UPSERTED",List.of(),"",data));
  }
  private PropertyView view(Property p){return new PropertyView(p.id,p.agentId,p.title,p.description,p.city,p.locality,p.address,p.lat,p.lng,p.bhk,p.type,p.purpose,p.price,p.status,p.images.stream().map(f->url(p.id,f)).toList());}
  private static String url(long id,String filename){return "/api/properties/"+id+"/images/"+filename;}
  private static String upper(String s){if(s==null)throw ApiException.bad("Value is required");return s.toUpperCase(Locale.ROOT);}
}
