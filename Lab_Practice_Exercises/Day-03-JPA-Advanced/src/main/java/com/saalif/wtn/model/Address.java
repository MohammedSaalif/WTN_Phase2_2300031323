package com.saalif.wtn.model;
import jakarta.persistence.*;
@Entity @Table(name="addresses")
public class Address {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long addressId;
    @Column(nullable=false) private String city;
    @Column(nullable=false) private String locality;
    public Address(){}
    public Address(String city,String locality){this.city=city;this.locality=locality;}
    public Long getAddressId(){return addressId;}
    public String getCity(){return city;} public void setCity(String city){this.city=city;}
    public String getLocality(){return locality;} public void setLocality(String locality){this.locality=locality;}
}
