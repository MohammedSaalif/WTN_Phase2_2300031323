package com.saalif.wtn.realestate.enquiries;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EnquiryRepository extends JpaRepository<Enquiry,Long>{
  List<Enquiry> findByCustomerIdOrderByIdDesc(long customerId);
  List<Enquiry> findByAgentIdOrderByIdDesc(long agentId);
}
