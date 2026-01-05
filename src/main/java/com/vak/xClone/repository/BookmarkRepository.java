package com.vak.xClone.repository;
import com.vak.xClone.model.Bookmark;
import com.vak.xClone.model.Post;
import com.vak.xClone.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {
  Optional<Bookmark> findByUserAndPost(User user, Post post);
  boolean existsByUserAndPost(User user, Post post);
  Page<Bookmark> findByUserOrderByCreatedAtDesc(User user, Pageable pageable);
  void deleteByUserAndPost(User user, Post post);
}