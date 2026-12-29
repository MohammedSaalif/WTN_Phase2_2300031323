package com.saalif.wtn.realestate.properties;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PropertyRepository extends JpaRepository<Property,Long>{
    List<Property> findByAgentIdOrderByIdDesc(Long agentId);
}
