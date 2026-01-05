package com.vak.xClone.controller;
import com.vak.xClone.model.Notification;
import com.vak.xClone.model.User;
import com.vak.xClone.service.NotificationService;
import com.vak.xClone.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
@Controller
public class NotificationController {
  private final UserService userService;
  private final NotificationService notificationService;
  public NotificationController(UserService userService, NotificationService notificationService) {
    this.userService = userService;
    this.notificationService = notificationService;
  }
  @GetMapping("/notifications")
  public String notifications(@AuthenticationPrincipal UserDetails userDetails, Model model) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    Page<Notification> notifications = notificationService.getNotifications(currentUser, PageRequest.of(0, 50));
    model.addAttribute("currentUser", currentUser);
    model.addAttribute("notifications", notifications.getContent());
    model.addAttribute("unreadNotifications", notificationService.getUnreadCount(currentUser));
    model.addAttribute("pageTitle", "Notifications");
    return "notifications";
  }
  @PostMapping("/notifications/read")
  public String markAllAsRead(@AuthenticationPrincipal UserDetails userDetails) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    notificationService.markAllAsRead(currentUser);
    return "redirect:/notifications";
  }
}