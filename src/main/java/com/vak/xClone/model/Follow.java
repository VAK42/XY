package com.vak.xClone.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "follows", uniqueConstraints = @UniqueConstraint(columnNames = {"followerId", "followingId"}))
public class Follow {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "followerId", nullable = false)
  private User follower;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "followingId", nullable = false)
  private User following;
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
  public User getFollower() {
    return follower;
  }
  public void setFollower(User follower) {
    this.follower = follower;
  }
  public User getFollowing() {
    return following;
  }
  public void setFollowing(User following) {
    this.following = following;
  }
  public LocalDateTime getCreatedAt() {
    return createdAt;
  }
  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }
}