package com.saalif.wtn.realestate.search;
import com.saalif.wtn.realestate.common.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
@Service
public class SearchService {
  private final SearchRepository listings;
  public SearchService(SearchRepository listings){this.listings=listings;}
  @KafkaListener(topics="property-events")
  @Transactional public void receive(String json){
     var e=Events.decode(json);long id=((Number)e.data().get("id")).longValue();
     if(e.kind().equals("PROPERTY_DELETED")){listings.deleteById(id);return;}
     if(!e.kind().equals("PROPERTY_UPSERTED"))return;
     PropertyView view=Events.convert(e.data(),PropertyView.class);
     SearchListing item=listings.findById(id).orElseGet(SearchListing::new);
     item.apply(view);listings.save(item);
  }
  @Transactional(readOnly=true)
  public Page<PropertyView> search(String city,String locality,Integer bhk,String type,String purpose,BigDecimal min,BigDecimal max,int page,int size,String sort){
     if(page<0||size<1||size>100||bhk!=null&&bhk<0||min!=null&&min.signum()<0||max!=null&&max.signum()<0||min!=null&&max!=null&&min.compareTo(max)>0)throw ApiException.bad("Invalid search filters");
     String[] parts=sort.split(",");
     if(parts.length!=2||!Set.of("price","title","bhk","id").contains(parts[0])||!Set.of("asc","desc").contains(parts[1]))throw ApiException.bad("Invalid sort");
     Specification<SearchListing> query=(root,q,cb)->{
        var conditions=new ArrayList<jakarta.persistence.criteria.Predicate>();
        conditions.add(cb.equal(root.get("status"),"AVAILABLE"));
        if(has(city))conditions.add(cb.like(cb.lower(root.get("city")),"%"+city.toLowerCase(Locale.ROOT)+"%"));
        if(has(locality))conditions.add(cb.like(cb.lower(root.get("locality")),"%"+locality.toLowerCase(Locale.ROOT)+"%"));
        if(bhk!=null)conditions.add(cb.equal(root.get("bhk"),bhk));
        if(has(type))conditions.add(cb.equal(root.get("type"),type.toUpperCase(Locale.ROOT)));
        if(has(purpose))conditions.add(cb.equal(root.get("purpose"),purpose.toUpperCase(Locale.ROOT)));
        if(min!=null)conditions.add(cb.ge(root.get("price"),min));if(max!=null)conditions.add(cb.le(root.get("price"),max));
        return cb.and(conditions.toArray(jakarta.persistence.criteria.Predicate[]::new));
     };
     return listings.findAll(query,PageRequest.of(page,size,Sort.by(Sort.Direction.fromString(parts[1]),parts[0]).and(Sort.by("id")))).map(SearchListing::view);
  }
  private static boolean has(String s){return s!=null&&!s.isBlank();}
}
