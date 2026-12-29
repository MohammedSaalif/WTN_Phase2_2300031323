package com.saalif.wtn.realestate.common;
import java.util.List;
import java.util.Map;
import java.util.UUID;
public record EventMessage(String eventId,String kind,List<Long> recipients,String message,Map<String,Object> data) {
    public static EventMessage create(String kind,List<Long> recipients,String message,Map<String,Object> data){
       return new EventMessage(UUID.randomUUID().toString(),kind,recipients,message,data);
    }
}
