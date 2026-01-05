package com.vak.xClone.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "notifications")
public class Notification {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "userId", nullable = false)
  private User user;
  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private NotificationType type;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "relatedUserId")
  private User relatedUser;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "relatedPostId")
  private Post relatedPost;
  private boolean isRead;
  @Column(nullable = false)
  private LocalDateTime createdAt;
  @PrePersist
  protected void onCreate() {
    createdAt = LocalDateTime.now();
  }
  public Long getId() {
    return id;
  }
  public void setId(Long id) {
    this.id = id;
  }
  public User getUser() {
    return user;
  }
  public void setUser(User user) {
    this.user = user;
  }
  public NotificationType getType() {
    return type;
  }
  public void setType(NotificationType type) {
    this.type = type;
  }
  public User getRelatedUser() {
    return relatedUser;
  }
  public void setRelatedUser(User relatedUser) {
    this.relatedUser = relatedUser;
  }
  public Post getRelatedPost() {
    return relatedPost;
  }
  public void setRelatedPost(Post relatedPost) {
    this.relatedPost = relatedPost;
  }
  public boolean isRead() {
    return isRead;
  }
  public void setRead(boolean read) {
    isRead = read;
  }
  public LocalDateTime getCreatedAt() {
    return createdAt;
  }
  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }
}