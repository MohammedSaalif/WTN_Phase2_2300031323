package com.saalif.wtn.realestate.users;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages={"com.saalif.wtn.realestate.users","com.saalif.wtn.realestate.common"})
public class UserServiceApplication {
    public static void main(String[] args) { SpringApplication.run(UserServiceApplication.class,args); }
}
