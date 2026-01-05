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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
@RequestMapping("/post")
public class PostController {
  private final UserService userService;
  private final PostService postService;
  private final NotificationService notificationService;
  public PostController(UserService userService, PostService postService,
             NotificationService notificationService) {
    this.userService = userService;
    this.postService = postService;
    this.notificationService = notificationService;
  }
  @GetMapping("/{id}")
  public String viewPost(@PathVariable Long id,
             @AuthenticationPrincipal UserDetails userDetails,
             Model model) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    Post post = postService.findById(id).orElseThrow();
    postService.incrementViewCount(post);
    Page<Post> replies = postService.getReplies(post, PageRequest.of(0, 50));
    model.addAttribute("currentUser", currentUser);
    model.addAttribute("post", post);
    model.addAttribute("replies", replies.getContent());
    model.addAttribute("isLiked", postService.isLikedByUser(currentUser, post));
    model.addAttribute("isBookmarked", postService.isBookmarkedByUser(currentUser, post));
    model.addAttribute("unreadNotifications", notificationService.getUnreadCount(currentUser));
    model.addAttribute("pageTitle", post.getUser().getDisplayName() + " On X");
    return "postDetail";
  }
  @PostMapping("/{id}/like")
  public String likePost(@PathVariable Long id,
             @AuthenticationPrincipal UserDetails userDetails,
             @RequestHeader(value = "Referer", required = false) String referer) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    Post post = postService.findById(id).orElseThrow();
    if (postService.isLikedByUser(currentUser, post)) {
      postService.unlikePost(currentUser, post);
    } else {
      postService.likePost(currentUser, post);
    }
    return "redirect:" + (referer != null ? referer : "/");
  }
  @PostMapping("/{id}/repost")
  public String repost(@PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails,
            RedirectAttributes redirectAttributes) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    Post originalPost = postService.findById(id).orElseThrow();
    postService.createRepost(currentUser, originalPost);
    redirectAttributes.addFlashAttribute("success", "Reposted Successfully");
    return "redirect:/";
  }
  @PostMapping("/{id}/reply")
  public String reply(@PathVariable Long id,
            @RequestParam String content,
            @AuthenticationPrincipal UserDetails userDetails,
            RedirectAttributes redirectAttributes) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    Post parentPost = postService.findById(id).orElseThrow();
    if (content == null || content.trim().isEmpty() || content.length() > 280) {
      redirectAttributes.addFlashAttribute("error", "Reply Must Be Between 1 And 280 Characters");
      return "redirect:/post/" + id;
    }
    postService.createReply(currentUser, content.trim(), parentPost);
    return "redirect:/post/" + id;
  }
  @PostMapping("/{id}/bookmark")
  public String bookmark(@PathVariable Long id,
             @AuthenticationPrincipal UserDetails userDetails,
             @RequestHeader(value = "Referer", required = false) String referer) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    Post post = postService.findById(id).orElseThrow();
    if (postService.isBookmarkedByUser(currentUser, post)) {
      postService.unbookmarkPost(currentUser, post);
    } else {
      postService.bookmarkPost(currentUser, post);
    }
    return "redirect:" + (referer != null ? referer : "/");
  }
  @PostMapping("/{id}/delete")
  public String deletePost(@PathVariable Long id,
              @AuthenticationPrincipal UserDetails userDetails,
              RedirectAttributes redirectAttributes) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    Post post = postService.findById(id).orElseThrow();
    if (!post.getUser().getId().equals(currentUser.getId())) {
      redirectAttributes.addFlashAttribute("error", "You Can Only Delete Your Own Posts");
      return "redirect:/";
    }
    postService.deletePost(post);
    redirectAttributes.addFlashAttribute("success", "Post Deleted");
    return "redirect:/";
  }
}