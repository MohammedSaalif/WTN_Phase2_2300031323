package com.saalif.wtn.realestate.visits;
 import org.springframework.boot.SpringApplication;
 import org.springframework.boot.autoconfigure.SpringBootApplication;
 import org.springframework.cloud.openfeign.EnableFeignClients;
@EnableFeignClients
 @SpringBootApplication(scanBasePackages={"com.saalif.wtn.realestate.visits","com.saalif.wtn.realestate.common"})
 public class VisitServiceApplication {
     public static void main(String[] args) { SpringApplication.run(VisitServiceApplication.class,args); }
 }
