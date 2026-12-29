package com.saalif.wtn.realestate.search;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.*;
import com.saalif.wtn.realestate.common.PropertyView;
@Entity @Table(name="search_listings")
public class SearchListing {
   @Id public Long id;
   public Long agentId;
   @Column(length=160) public String title;
   @Column(length=2000) public String description;
   @Column(length=80) public String city;
   @Column(length=100) public String locality;
   @Column(length=240) public String address;
   public Double lat;public Double lng;public Integer bhk;
   @Column(length=20) public String type;
   @Column(length=10) public String purpose;
   @Column(precision=15,scale=2) public BigDecimal price;
   @Column(length=15) public String status;
   @ElementCollection(fetch=FetchType.EAGER)
   @CollectionTable(name="search_images",joinColumns=@JoinColumn(name="property_id"))
   @Column(name="url",length=200) public List<String> images=new ArrayList<>();
   protected SearchListing(){}
   public void apply(PropertyView v){
      id=v.id();agentId=v.agentId();title=v.title();description=v.description();city=v.city();locality=v.locality();address=v.address();
      lat=v.lat();lng=v.lng();bhk=v.bhk();type=v.type();purpose=v.purpose();price=v.price();status=v.status();
      images.clear();images.addAll(v.images()==null?List.of():v.images());
   }
   public PropertyView view(){return new PropertyView(id,agentId,title,description,city,locality,address,lat,lng,bhk,type,purpose,price,status,List.copyOf(images));}
}
