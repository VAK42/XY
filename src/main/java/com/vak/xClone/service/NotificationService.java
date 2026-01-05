package com.vak.xClone.service;
import com.vak.xClone.model.Notification;
import com.vak.xClone.model.NotificationType;
import com.vak.xClone.model.Post;
import com.vak.xClone.model.User;
import com.vak.xClone.repository.NotificationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
@Transactional
public class NotificationService {
  private final NotificationRepository notificationRepository;
  public NotificationService(NotificationRepository notificationRepository) {
    this.notificationRepository = notificationRepository;
  }
  public void createNotification(User user, NotificationType type, User relatedUser, Post relatedPost) {
    Notification notification = new Notification();
    notification.setUser(user);
    notification.setType(type);
    notification.setRelatedUser(relatedUser);
    notification.setRelatedPost(relatedPost);
    notificationRepository.save(notification);
  }
  public Page<Notification> getNotifications(User user, Pageable pageable) {
    return notificationRepository.findByUserOrderByCreatedAtDesc(user, pageable);
  }
  public long getUnreadCount(User user) {
    return notificationRepository.countByUserAndIsReadFalse(user);
  }
  public void markAllAsRead(User user) {
    notificationRepository.markAllAsRead(user);
  }
}