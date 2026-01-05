package com.vak.xClone.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "users")
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @NotBlank
  @Size(min = 3, max = 15)
  @Column(unique = true, nullable = false)
  private String username;
  @NotBlank
  @Size(max = 50)
  @Column(nullable = false)
  private String displayName;
  @NotBlank
  @Email
  @Column(unique = true, nullable = false)
  private String email;
  @NotBlank
  @Column(nullable = false)
  private String passwordHash;
  @Size(max = 160)
  private String bio;
  @Size(max = 30)
  private String location;
  @Size(max = 100)
  private String website;
  private String avatarUrl;
  private String bannerUrl;
  private boolean verified;
  private int followerCount;
  private int followingCount;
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
  public String getUsername() {
    return username;
  }
  public void setUsername(String username) {
    this.username = username;
  }
  public String getDisplayName() {
    return displayName;
  }
  public void setDisplayName(String displayName) {
    this.displayName = displayName;
  }
  public String getEmail() {
    return email;
  }
  public void setEmail(String email) {
    this.email = email;
  }
  public String getPasswordHash() {
    return passwordHash;
  }
  public void setPasswordHash(String passwordHash) {
    this.passwordHash = passwordHash;
  }
  public String getBio() {
    return bio;
  }
  public void setBio(String bio) {
    this.bio = bio;
  }
  public String getLocation() {
    return location;
  }
  public void setLocation(String location) {
    this.location = location;
  }
  public String getWebsite() {
    return website;
  }
  public void setWebsite(String website) {
    this.website = website;
  }
  public String getAvatarUrl() {
    return avatarUrl;
  }
  public void setAvatarUrl(String avatarUrl) {
    this.avatarUrl = avatarUrl;
  }
  public String getBannerUrl() {
    return bannerUrl;
  }
  public void setBannerUrl(String bannerUrl) {
    this.bannerUrl = bannerUrl;
  }
  public boolean isVerified() {
    return verified;
  }
  public void setVerified(boolean verified) {
    this.verified = verified;
  }
  public int getFollowerCount() {
    return followerCount;
  }
  public void setFollowerCount(int followerCount) {
    this.followerCount = followerCount;
  }
  public int getFollowingCount() {
    return followingCount;
  }
  public void setFollowingCount(int followingCount) {
    this.followingCount = followingCount;
  }
  public LocalDateTime getCreatedAt() {
    return createdAt;
  }
  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }
}