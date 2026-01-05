package com.vak.xClone.controller;
import com.vak.xClone.model.Follow;
import com.vak.xClone.model.Post;
import com.vak.xClone.model.User;
import com.vak.xClone.service.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
public class ProfileController {
  private final UserService userService;
  private final FeedService feedService;
  private final FollowService followService;
  private final PostService postService;
  private final NotificationService notificationService;
  public ProfileController(UserService userService, FeedService feedService,
              FollowService followService, PostService postService,
              NotificationService notificationService) {
    this.userService = userService;
    this.feedService = feedService;
    this.followService = followService;
    this.postService = postService;
    this.notificationService = notificationService;
  }
  @GetMapping("/{username}")
  public String viewProfile(@PathVariable String username,
               @RequestParam(defaultValue = "posts") String tab,
               @AuthenticationPrincipal UserDetails userDetails,
               Model model) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    User profileUser = userService.findByUsername(username).orElseThrow();
    Page<Post> posts;
    if ("replies".equals(tab)) {
      posts = feedService.getUserReplies(profileUser, PageRequest.of(0, 20));
    } else {
      posts = feedService.getUserTimeline(profileUser, PageRequest.of(0, 20));
    }
    model.addAttribute("currentUser", currentUser);
    model.addAttribute("profileUser", profileUser);
    model.addAttribute("posts", posts.getContent());
    model.addAttribute("postCount", postService.getPostCount(profileUser));
    model.addAttribute("isFollowing", followService.isFollowing(currentUser, profileUser));
    model.addAttribute("isOwnProfile", currentUser.getId().equals(profileUser.getId()));
    model.addAttribute("activeTab", tab);
    model.addAttribute("unreadNotifications", notificationService.getUnreadCount(currentUser));
    model.addAttribute("pageTitle", profileUser.getDisplayName() + " (@" + profileUser.getUsername() + ")");
    return "profile";
  }
  @GetMapping("/{username}/followers")
  public String viewFollowers(@PathVariable String username,
                @AuthenticationPrincipal UserDetails userDetails,
                Model model) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    User profileUser = userService.findByUsername(username).orElseThrow();
    Page<Follow> followers = followService.getFollowers(profileUser, PageRequest.of(0, 50));
    java.util.List<User> users = followers.getContent().stream()
      .map(Follow::getFollower).toList();
    model.addAttribute("currentUser", currentUser);
    model.addAttribute("profileUser", profileUser);
    model.addAttribute("users", users);
    model.addAttribute("listType", "Followers");
    model.addAttribute("unreadNotifications", notificationService.getUnreadCount(currentUser));
    model.addAttribute("pageTitle", "Followers");
    return "followList";
  }
  @GetMapping("/{username}/following")
  public String viewFollowing(@PathVariable String username,
                @AuthenticationPrincipal UserDetails userDetails,
                Model model) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    User profileUser = userService.findByUsername(username).orElseThrow();
    Page<Follow> following = followService.getFollowing(profileUser, PageRequest.of(0, 50));
    java.util.List<User> users = following.getContent().stream()
      .map(Follow::getFollowing).toList();
    model.addAttribute("currentUser", currentUser);
    model.addAttribute("profileUser", profileUser);
    model.addAttribute("users", users);
    model.addAttribute("listType", "Following");
    model.addAttribute("unreadNotifications", notificationService.getUnreadCount(currentUser));
    model.addAttribute("pageTitle", "Following");
    return "followList";
  }
  @PostMapping("/{username}/follow")
  public String toggleFollow(@PathVariable String username,
               @AuthenticationPrincipal UserDetails userDetails,
               @RequestHeader(value = "Referer", required = false) String referer) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    User targetUser = userService.findByUsername(username).orElseThrow();
    if (followService.isFollowing(currentUser, targetUser)) {
      followService.unfollow(currentUser, targetUser);
    } else {
      followService.follow(currentUser, targetUser);
    }
    return "redirect:" + (referer != null ? referer : "/" + username);
  }
  @GetMapping("/settings")
  public String settingsPage(@AuthenticationPrincipal UserDetails userDetails, Model model) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    model.addAttribute("currentUser", currentUser);
    model.addAttribute("unreadNotifications", notificationService.getUnreadCount(currentUser));
    model.addAttribute("pageTitle", "Settings");
    return "settings";
  }
  @PostMapping("/settings")
  public String updateSettings(@AuthenticationPrincipal UserDetails userDetails,
                @RequestParam String displayName,
                @RequestParam(required = false) String bio,
                @RequestParam(required = false) String location,
                @RequestParam(required = false) String website,
                RedirectAttributes redirectAttributes) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    userService.updateProfile(currentUser, displayName, bio, location, website);
    redirectAttributes.addFlashAttribute("success", "Profile Updated Successfully");
    return "redirect:/settings";
  }
}