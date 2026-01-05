package com.vak.xClone.service;
import com.vak.xClone.model.Follow;
import com.vak.xClone.model.NotificationType;
import com.vak.xClone.model.User;
import com.vak.xClone.repository.FollowRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
@Transactional
public class FollowService {
  private final FollowRepository followRepository;
  private final UserService userService;
  private final NotificationService notificationService;
  public FollowService(FollowRepository followRepository, UserService userService,
            NotificationService notificationService) {
    this.followRepository = followRepository;
    this.userService = userService;
    this.notificationService = notificationService;
  }
  public void follow(User follower, User following) {
    if (follower.getId().equals(following.getId())) {
      return;
    }
    if (!followRepository.existsByFollowerAndFollowing(follower, following)) {
      Follow follow = new Follow();
      follow.setFollower(follower);
      follow.setFollowing(following);
      followRepository.save(follow);
      userService.updateFollowingCount(follower, 1);
      userService.updateFollowerCount(following, 1);
      notificationService.createNotification(following, NotificationType.FOLLOW, follower, null);
    }
  }
  public void unfollow(User follower, User following) {
    followRepository.findByFollowerAndFollowing(follower, following).ifPresent(follow -> {
      followRepository.delete(follow);
      userService.updateFollowingCount(follower, -1);
      userService.updateFollowerCount(following, -1);
    });
  }
  public boolean isFollowing(User follower, User following) {
    return followRepository.existsByFollowerAndFollowing(follower, following);
  }
  public Page<Follow> getFollowers(User user, Pageable pageable) {
    return followRepository.findByFollowingOrderByCreatedAtDesc(user, pageable);
  }
  public Page<Follow> getFollowing(User user, Pageable pageable) {
    return followRepository.findByFollowerOrderByCreatedAtDesc(user, pageable);
  }
}