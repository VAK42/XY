package com.vak.xClone.repository;
import com.vak.xClone.model.Post;
import com.vak.xClone.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface PostRepository extends JpaRepository<Post, Long> {
  Page<Post> findByUserAndParentPostIsNullOrderByCreatedAtDesc(User user, Pageable pageable);
  Page<Post> findByParentPostIsNullOrderByCreatedAtDesc(Pageable pageable);
  Page<Post> findByParentPostOrderByCreatedAtAsc(Post parentPost, Pageable pageable);
  @Query("SELECT p FROM Post p WHERE p.user IN :users AND p.parentPost IS NULL ORDER BY p.createdAt DESC")
  Page<Post> findHomeFeed(@Param("users") List<User> users, Pageable pageable);
  @Query("SELECT p FROM Post p WHERE p.parentPost IS NULL ORDER BY (p.likeCount + p.repostCount + p.replyCount) DESC, p.createdAt DESC")
  Page<Post> findTrending(Pageable pageable);
  @Query("SELECT p FROM Post p WHERE p.parentPost IS NULL AND (LOWER(p.content) LIKE LOWER(CONCAT('%', :query, '%')))")
  Page<Post> searchPosts(@Param("query") String query, Pageable pageable);
  @Query("SELECT p FROM Post p WHERE p.user = :user AND p.parentPost IS NOT NULL ORDER BY p.createdAt DESC")
  Page<Post> findRepliesByUser(@Param("user") User user, Pageable pageable);
  long countByUser(User user);
}