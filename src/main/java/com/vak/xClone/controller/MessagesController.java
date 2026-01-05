package com.vak.xClone.controller;
import com.vak.xClone.model.User;
import com.vak.xClone.service.NotificationService;
import com.vak.xClone.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class MessagesController {
  private final UserService userService;
  private final NotificationService notificationService;
  public MessagesController(UserService userService, NotificationService notificationService) {
    this.userService = userService;
    this.notificationService = notificationService;
  }
  @GetMapping("/messages")
  public String messages(@AuthenticationPrincipal UserDetails userDetails, Model model) {
    User currentUser = userService.findByUsername(userDetails.getUsername()).orElseThrow();
    model.addAttribute("currentUser", currentUser);
    model.addAttribute("unreadNotifications", notificationService.getUnreadCount(currentUser));
    model.addAttribute("pageTitle", "Messages");
    return "messages";
  }
}