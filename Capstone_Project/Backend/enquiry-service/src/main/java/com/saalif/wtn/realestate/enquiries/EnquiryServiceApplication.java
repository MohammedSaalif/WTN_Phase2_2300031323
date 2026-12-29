package com.saalif.wtn.realestate.enquiries;
 import org.springframework.boot.SpringApplication;
 import org.springframework.boot.autoconfigure.SpringBootApplication;
 import org.springframework.cloud.openfeign.EnableFeignClients;
@EnableFeignClients
 @SpringBootApplication(scanBasePackages={"com.saalif.wtn.realestate.enquiries","com.saalif.wtn.realestate.common"})
 public class EnquiryServiceApplication {
     public static void main(String[] args) { SpringApplication.run(EnquiryServiceApplication.class,args); }
 }
