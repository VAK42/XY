package com.vak.xClone.repository;
import com.vak.xClone.model.Like;
import com.vak.xClone.model.Post;
import com.vak.xClone.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface LikeRepository extends JpaRepository<Like, Long> {
  Optional<Like> findByUserAndPost(User user, Post post);
  boolean existsByUserAndPost(User user, Post post);
  Page<Like> findByUserOrderByCreatedAtDesc(User user, Pageable pageable);
  void deleteByUserAndPost(User user, Post post);
}