package com.saalif.wtn.realestate.common;
import java.util.concurrent.TimeUnit;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.*;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;
@Component
public class Events {
    private static final JsonMapper JSON=JsonMapper.builder().build();
    private final KafkaTemplate<String,String> kafka;
    public Events(KafkaTemplate<String,String> kafka){this.kafka=kafka;}
    public static EventMessage decode(String json){return JSON.readValue(json,EventMessage.class);}
    public static <T> T convert(Object value,Class<T> type){return JSON.convertValue(value,type);}
    public void send(String topic,String key,EventMessage event){
       try { kafka.send(topic,key,JSON.writeValueAsString(event)).get(8,TimeUnit.SECONDS); }
       catch(Exception e){if(e instanceof InterruptedException) Thread.currentThread().interrupt(); throw ApiException.unavailable("Event broker unavailable; please retry.");}
    }
    @Bean NewTopic userEvents(){return TopicBuilder.name("user-events").partitions(1).replicas(1).build();}
    @Bean NewTopic propertyEvents(){return TopicBuilder.name("property-events").partitions(1).replicas(1).build();}
    @Bean NewTopic enquiryEvents(){return TopicBuilder.name("enquiry-events").partitions(1).replicas(1).build();}
    @Bean NewTopic visitEvents(){return TopicBuilder.name("visit-events").partitions(1).replicas(1).build();}
}
