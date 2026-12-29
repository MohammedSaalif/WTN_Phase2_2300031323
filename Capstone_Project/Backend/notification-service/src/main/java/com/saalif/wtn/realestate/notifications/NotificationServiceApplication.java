package com.saalif.wtn.realestate.notifications;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages={"com.saalif.wtn.realestate.notifications","com.saalif.wtn.realestate.common"})
public class NotificationServiceApplication {
    public static void main(String[] args) { SpringApplication.run(NotificationServiceApplication.class,args); }
}
