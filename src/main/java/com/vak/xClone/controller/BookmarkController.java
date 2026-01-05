package com.vak.xClone.controller;
import com.vak.xClone.model.Bookmark;
import com.vak.xClone.model.User;
import com.vak.xClone.repository.BookmarkRepository;
import com.vak.xClone.service.NotificationService;
import com.vak.xClone.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class BookmarkController {
  private final UserService userService;
  private final BookmarkRepository bookmarkRepository;
  private final NotificationService notificationService;
  public BookmarkController(UserService userService, BookmarkRepository bookmarkRepository,
               NotificationService notificationService) {
    this.userService = userService;
    this.bookmarkRepository = bookmarkRepository;
    this.notificationService = notificationService;
  }
  @GetMapping("/bookmarks")
  public String bookmarks(@AuthenticationPrincipal UserDetails userDetails, Model model) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    Page<Bookmark> bookmarks = bookmarkRepository.findByUserOrderByCreatedAtDesc(currentUser, PageRequest.of(0, 50));
    model.addAttribute("currentUser", currentUser);
    model.addAttribute("bookmarks", bookmarks.getContent());
    model.addAttribute("unreadNotifications", notificationService.getUnreadCount(currentUser));
    model.addAttribute("pageTitle", "Bookmarks");
    return "bookmarks";
  }
}