package com.saalif.wtn.realestate.visits;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface VisitRepository extends JpaRepository<Visit,Long>{
  List<Visit> findByCustomerIdOrderByScheduledAtAsc(long customerId);
  List<Visit> findByAgentIdOrderByScheduledAtAsc(long agentId);
  boolean existsBySlotKey(String slotKey);
}
