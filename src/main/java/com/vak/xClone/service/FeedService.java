package com.vak.xClone.service;
import com.vak.xClone.model.Post;
import com.vak.xClone.model.User;
import com.vak.xClone.repository.FollowRepository;
import com.vak.xClone.repository.PostRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
@Service
public class FeedService {
  private final PostRepository postRepository;
  private final FollowRepository followRepository;
  public FeedService(PostRepository postRepository, FollowRepository followRepository) {
    this.postRepository = postRepository;
    this.followRepository = followRepository;
  }
  public Page<Post> getHomeFeed(User user, Pageable pageable) {
    List<User> followingUsers = followRepository.findFollowingUsers(user);
    List<User> feedUsers = new ArrayList<>(followingUsers);
    feedUsers.add(user);
    return postRepository.findHomeFeed(feedUsers, pageable);
  }
  public Page<Post> getExploreFeed(Pageable pageable) {
    return postRepository.findByParentPostIsNullOrderByCreatedAtDesc(pageable);
  }
  public Page<Post> getTrending(Pageable pageable) {
    return postRepository.findTrending(pageable);
  }
  public Page<Post> getUserTimeline(User user, Pageable pageable) {
    return postRepository.findByUserAndParentPostIsNullOrderByCreatedAtDesc(user, pageable);
  }
  public Page<Post> getUserReplies(User user, Pageable pageable) {
    return postRepository.findRepliesByUser(user, pageable);
  }
  public Page<Post> searchPosts(String query, Pageable pageable) {
    return postRepository.searchPosts(query, pageable);
  }
}