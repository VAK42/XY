package com.vak.xClone.repository;
import com.vak.xClone.model.Notification;
import com.vak.xClone.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface NotificationRepository extends JpaRepository<Notification, Long> {
  Page<Notification> findByUserOrderByCreatedAtDesc(User user, Pageable pageable);
  long countByUserAndIsReadFalse(User user);
  @Modifying
  @Query("UPDATE Notification n SET n.isRead = true WHERE n.user = :user")
  void markAllAsRead(@Param("user") User user);
}