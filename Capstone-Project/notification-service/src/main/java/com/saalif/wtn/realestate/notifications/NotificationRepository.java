package com.saalif.wtn.realestate.notifications;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface NotificationRepository extends JpaRepository<Notification,Long>{
   List<Notification> findByUserIdOrderByIdDesc(long userId);
   boolean existsByEventIdAndUserId(String eventId,long userId);
}
