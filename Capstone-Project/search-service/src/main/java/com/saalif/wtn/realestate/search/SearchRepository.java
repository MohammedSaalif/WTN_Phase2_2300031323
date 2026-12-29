package com.saalif.wtn.realestate.search;
import org.springframework.data.jpa.repository.*;
public interface SearchRepository extends JpaRepository<SearchListing,Long>,JpaSpecificationExecutor<SearchListing>{}
