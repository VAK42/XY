package com.vak.xClone.repository;
import com.vak.xClone.model.Follow;
import com.vak.xClone.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;
public interface FollowRepository extends JpaRepository<Follow, Long> {
  Optional<Follow> findByFollowerAndFollowing(User follower, User following);
  boolean existsByFollowerAndFollowing(User follower, User following);
  Page<Follow> findByFollowerOrderByCreatedAtDesc(User follower, Pageable pageable);
  Page<Follow> findByFollowingOrderByCreatedAtDesc(User following, Pageable pageable);
  @Query("SELECT f.following FROM Follow f WHERE f.follower = :user")
  List<User> findFollowingUsers(@Param("user") User user);
  void deleteByFollowerAndFollowing(User follower, User following);
  long countByFollower(User follower);
  long countByFollowing(User following);
}