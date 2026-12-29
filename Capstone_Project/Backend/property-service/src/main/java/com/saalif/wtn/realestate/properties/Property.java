package com.saalif.wtn.realestate.properties;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.*;
@Entity @Table(name="properties")
public class Property {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
  @Column(nullable=false) public Long agentId;
  @Column(nullable=false,length=160) public String title;
  @Column(nullable=false,length=2000) public String description;
  @Column(nullable=false,length=80) public String city;
  @Column(nullable=false,length=100) public String locality;
  @Column(nullable=false,length=240) public String address;
  public Double lat; public Double lng;
  @Column(nullable=false) public Integer bhk;
  @Column(nullable=false,length=20) public String type;
  @Column(nullable=false,length=10) public String purpose;
  @Column(nullable=false,precision=15,scale=2) public BigDecimal price;
  @Column(nullable=false,length=15) public String status="AVAILABLE";
  @ElementCollection(fetch=FetchType.EAGER)
  @CollectionTable(name="property_images",joinColumns=@JoinColumn(name="property_id"))
  @Column(name="filename",length=100)
  public List<String> images=new ArrayList<>();
  protected Property(){}
}
