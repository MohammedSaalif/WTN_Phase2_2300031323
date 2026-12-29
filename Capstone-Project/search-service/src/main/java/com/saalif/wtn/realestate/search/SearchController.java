package com.saalif.wtn.realestate.search;
import com.saalif.wtn.realestate.common.PropertyView;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/search")
public class SearchController {
  public record Results(List<PropertyView> content,long totalElements,int totalPages,int number,int size){}
  private final SearchService service;
  public SearchController(SearchService service){this.service=service;}
  @GetMapping Results search(@RequestParam(required=false) String city,@RequestParam(required=false) String locality,
    @RequestParam(required=false) Integer bhk,@RequestParam(required=false) String type,@RequestParam(required=false) String purpose,
    @RequestParam(required=false) BigDecimal minPrice,@RequestParam(required=false) BigDecimal maxPrice,
    @RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="12") int size,@RequestParam(defaultValue="price,asc") String sort){
     var p=service.search(city,locality,bhk,type,purpose,minPrice,maxPrice,page,size,sort);
     return new Results(p.getContent(),p.getTotalElements(),p.getTotalPages(),p.getNumber(),p.getSize());
  }
}
