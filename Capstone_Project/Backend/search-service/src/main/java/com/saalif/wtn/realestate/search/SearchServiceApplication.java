package com.saalif.wtn.realestate.search;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages={"com.saalif.wtn.realestate.search","com.saalif.wtn.realestate.common"})
public class SearchServiceApplication {
    public static void main(String[] args) { SpringApplication.run(SearchServiceApplication.class,args); }
}
