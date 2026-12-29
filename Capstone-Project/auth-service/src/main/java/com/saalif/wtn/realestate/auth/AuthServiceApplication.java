package com.saalif.wtn.realestate.auth;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages={"com.saalif.wtn.realestate.auth","com.saalif.wtn.realestate.common"})
public class AuthServiceApplication {
    public static void main(String[] args) { SpringApplication.run(AuthServiceApplication.class,args); }
}
