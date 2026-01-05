package com.vak.xClone.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "posts")
public class Post {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @NotBlank
  @Size(max = 280)
  @Column(nullable = false, length = 280)
  private String content;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "userId", nullable = false)
  private User user;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "parentPostId")
  private Post parentPost;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "repostOfId")
  private Post repostOf;
  private int likeCount;
  private int repostCount;
  private int replyCount;
  private int viewCount;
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
  public String getContent() {
    return content;
  }
  public void setContent(String content) {
    this.content = content;
  }
  public User getUser() {
    return user;
  }
  public void setUser(User user) {
    this.user = user;
  }
  public Post getParentPost() {
    return parentPost;
  }
  public void setParentPost(Post parentPost) {
    this.parentPost = parentPost;
  }
  public Post getRepostOf() {
    return repostOf;
  }
  public void setRepostOf(Post repostOf) {
    this.repostOf = repostOf;
  }
  public int getLikeCount() {
    return likeCount;
  }
  public void setLikeCount(int likeCount) {
    this.likeCount = likeCount;
  }
  public int getRepostCount() {
    return repostCount;
  }
  public void setRepostCount(int repostCount) {
    this.repostCount = repostCount;
  }
  public int getReplyCount() {
    return replyCount;
  }
  public void setReplyCount(int replyCount) {
    this.replyCount = replyCount;
  }
  public int getViewCount() {
    return viewCount;
  }
  public void setViewCount(int viewCount) {
    this.viewCount = viewCount;
  }
  public LocalDateTime getCreatedAt() {
    return createdAt;
  }
  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }
  public boolean isRepost() {
    return repostOf != null;
  }
  public boolean isReply() {
    return parentPost != null;
  }
}