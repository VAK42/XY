package com.vak.xClone.service;
import com.vak.xClone.model.*;
import com.vak.xClone.repository.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;
@Service
@Transactional
public class PostService {
  private final PostRepository postRepository;
  private final LikeRepository likeRepository;
  private final BookmarkRepository bookmarkRepository;
  private final NotificationService notificationService;
  public PostService(PostRepository postRepository, LikeRepository likeRepository,
           BookmarkRepository bookmarkRepository, NotificationService notificationService) {
    this.postRepository = postRepository;
    this.likeRepository = likeRepository;
    this.bookmarkRepository = bookmarkRepository;
    this.notificationService = notificationService;
  }
  public Post createPost(User user, String content) {
    Post post = new Post();
    post.setUser(user);
    post.setContent(content);
    return postRepository.save(post);
  }
  public Post createReply(User user, String content, Post parentPost) {
    Post reply = new Post();
    reply.setUser(user);
    reply.setContent(content);
    reply.setParentPost(parentPost);
    parentPost.setReplyCount(parentPost.getReplyCount() + 1);
    postRepository.save(parentPost);
    Post savedReply = postRepository.save(reply);
    if (!parentPost.getUser().getId().equals(user.getId())) {
      notificationService.createNotification(parentPost.getUser(), NotificationType.REPLY, user, savedReply);
    }
    return savedReply;
  }
  public Post createRepost(User user, Post originalPost) {
    Post repost = new Post();
    repost.setUser(user);
    repost.setContent(originalPost.getContent());
    repost.setRepostOf(originalPost);
    originalPost.setRepostCount(originalPost.getRepostCount() + 1);
    postRepository.save(originalPost);
    Post savedRepost = postRepository.save(repost);
    if (!originalPost.getUser().getId().equals(user.getId())) {
      notificationService.createNotification(originalPost.getUser(), NotificationType.REPOST, user, originalPost);
    }
    return savedRepost;
  }
  public Optional<Post> findById(Long id) {
    return postRepository.findById(id);
  }
  public void deletePost(Post post) {
    postRepository.delete(post);
  }
  public void likePost(User user, Post post) {
    if (!likeRepository.existsByUserAndPost(user, post)) {
      Like like = new Like();
      like.setUser(user);
      like.setPost(post);
      likeRepository.save(like);
      post.setLikeCount(post.getLikeCount() + 1);
      postRepository.save(post);
      if (!post.getUser().getId().equals(user.getId())) {
        notificationService.createNotification(post.getUser(), NotificationType.LIKE, user, post);
      }
    }
  }
  public void unlikePost(User user, Post post) {
    likeRepository.findByUserAndPost(user, post).ifPresent(like -> {
      likeRepository.delete(like);
      post.setLikeCount(Math.max(0, post.getLikeCount() - 1));
      postRepository.save(post);
    });
  }
  public boolean isLikedByUser(User user, Post post) {
    return likeRepository.existsByUserAndPost(user, post);
  }
  public void bookmarkPost(User user, Post post) {
    if (!bookmarkRepository.existsByUserAndPost(user, post)) {
      Bookmark bookmark = new Bookmark();
      bookmark.setUser(user);
      bookmark.setPost(post);
      bookmarkRepository.save(bookmark);
    }
  }
  public void unbookmarkPost(User user, Post post) {
    bookmarkRepository.findByUserAndPost(user, post).ifPresent(bookmarkRepository::delete);
  }
  public boolean isBookmarkedByUser(User user, Post post) {
    return bookmarkRepository.existsByUserAndPost(user, post);
  }
  public Page<Post> getReplies(Post post, Pageable pageable) {
    return postRepository.findByParentPostOrderByCreatedAtAsc(post, pageable);
  }
  public void incrementViewCount(Post post) {
    post.setViewCount(post.getViewCount() + 1);
    postRepository.save(post);
  }
  public long getPostCount(User user) {
    return postRepository.countByUser(user);
  }
}