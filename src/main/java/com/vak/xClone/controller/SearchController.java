package com.vak.xClone.controller;
import com.vak.xClone.model.Post;
import com.vak.xClone.model.User;
import com.vak.xClone.service.FeedService;
import com.vak.xClone.service.NotificationService;
import com.vak.xClone.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
public class SearchController {
  private final UserService userService;
  private final FeedService feedService;
  private final NotificationService notificationService;
  public SearchController(UserService userService, FeedService feedService,
              NotificationService notificationService) {
    this.userService = userService;
    this.feedService = feedService;
    this.notificationService = notificationService;
  }
  @GetMapping("/search")
  public String search(@RequestParam(required = false) String q,
            @RequestParam(defaultValue = "posts") String type,
            @AuthenticationPrincipal UserDetails userDetails,
            Model model) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    model.addAttribute("currentUser", currentUser);
    model.addAttribute("query", q);
    model.addAttribute("activeType", type);
    model.addAttribute("unreadNotifications", notificationService.getUnreadCount(currentUser));
    model.addAttribute("pageTitle", q != null ? "Search: " + q : "Search");
    if (q != null && !q.trim().isEmpty()) {
      if ("users".equals(type)) {
        Page<User> users = userService.searchUsers(q.trim(), PageRequest.of(0, 20));
        model.addAttribute("users", users.getContent());
      } else {
        Page<Post> posts = feedService.searchPosts(q.trim(), PageRequest.of(0, 20));
        model.addAttribute("posts", posts.getContent());
      }
    }
    return "search";
  }
}