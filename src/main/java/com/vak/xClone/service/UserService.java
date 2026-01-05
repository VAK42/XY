package com.vak.xClone.service;
import com.vak.xClone.model.User;
import com.vak.xClone.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;
@Service
@Transactional
public class UserService {
  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
  }
  public User register(String username, String displayName, String email, String password) {
    if (userRepository.existsByUsername(username)) {
      throw new IllegalArgumentException("Username Already Taken");
    }
    if (userRepository.existsByEmail(email)) {
      throw new IllegalArgumentException("Email Already Registered");
    }
    User user = new User();
    user.setUsername(username);
    user.setDisplayName(displayName);
    user.setEmail(email);
    user.setPasswordHash(passwordEncoder.encode(password));
    return userRepository.save(user);
  }
  public Optional<User> findByUsername(String username) {
    return userRepository.findByUsername(username);
  }
  public Optional<User> findById(Long id) {
    return userRepository.findById(id);
  }
  public User updateProfile(User user, String displayName, String bio, String location, String website) {
    user.setDisplayName(displayName);
    user.setBio(bio);
    user.setLocation(location);
    user.setWebsite(website);
    return userRepository.save(user);
  }
  public Page<User> searchUsers(String query, Pageable pageable) {
    return userRepository.searchUsers(query, pageable);
  }
  public void updateFollowerCount(User user, int delta) {
    user.setFollowerCount(Math.max(0, user.getFollowerCount() + delta));
    userRepository.save(user);
  }
  public void updateFollowingCount(User user, int delta) {
    user.setFollowingCount(Math.max(0, user.getFollowingCount() + delta));
    userRepository.save(user);
  }
}