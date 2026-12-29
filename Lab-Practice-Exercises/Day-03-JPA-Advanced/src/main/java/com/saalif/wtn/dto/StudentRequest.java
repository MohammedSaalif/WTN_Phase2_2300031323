package com.saalif.wtn.dto;
import java.util.List;
public record StudentRequest(String studentName,String email,Double marks,Long departmentId,String city,String locality,List<Long> courseIds) {}
