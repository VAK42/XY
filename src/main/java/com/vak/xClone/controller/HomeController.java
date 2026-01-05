package com.vak.xClone.controller;
import com.vak.xClone.model.Post;
import com.vak.xClone.model.User;
import com.vak.xClone.service.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
public class HomeController {
  private final UserService userService;
  private final FeedService feedService;
  private final PostService postService;
  private final NotificationService notificationService;
  public HomeController(UserService userService, FeedService feedService,
             PostService postService, NotificationService notificationService) {
    this.userService = userService;
    this.feedService = feedService;
    this.postService = postService;
    this.notificationService = notificationService;
  }
  @GetMapping("/")
  public String home(@AuthenticationPrincipal UserDetails userDetails, Model model) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    Page<Post> posts = feedService.getHomeFeed(currentUser, PageRequest.of(0, 20));
    model.addAttribute("currentUser", currentUser);
    model.addAttribute("posts", posts.getContent());
    model.addAttribute("unreadNotifications", notificationService.getUnreadCount(currentUser));
    model.addAttribute("pageTitle", "Home");
    return "home";
  }
  @PostMapping("/post")
  public String createPost(@AuthenticationPrincipal UserDetails userDetails,
              @RequestParam String content,
              RedirectAttributes redirectAttributes) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    if (content == null || content.trim().isEmpty() || content.length() > 280) {
      redirectAttributes.addFlashAttribute("error", "Post Must Be Between 1 And 280 Characters");
      return "redirect:/";
    }
    postService.createPost(currentUser, content.trim());
    return "redirect:/";
  }
  @GetMapping("/explore")
  public String explore(@AuthenticationPrincipal UserDetails userDetails, Model model) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    Page<Post> posts = feedService.getExploreFeed(PageRequest.of(0, 20));
    Page<Post> trending = feedService.getTrending(PageRequest.of(0, 5));
    model.addAttribute("currentUser", currentUser);
    model.addAttribute("posts", posts.getContent());
    model.addAttribute("trendingPosts", trending.getContent());
    model.addAttribute("unreadNotifications", notificationService.getUnreadCount(currentUser));
    model.addAttribute("pageTitle", "Explore");
    return "explore";
  }
}