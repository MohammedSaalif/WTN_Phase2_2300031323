package com.saalif.wtn.realestate.common;
import java.math.BigDecimal;
import java.util.List;
public record PropertyView(Long id,Long agentId,String title,String description,String city,String locality,
                           String address,Double lat,Double lng,Integer bhk,String type,String purpose,
                           BigDecimal price,String status,List<String> images) {}
