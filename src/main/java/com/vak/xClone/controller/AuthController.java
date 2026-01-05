package com.vak.xClone.controller;
import com.vak.xClone.service.UserService;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
public class AuthController {
  private final UserService userService;
  public AuthController(UserService userService) {
    this.userService = userService;
  }
  @GetMapping("/login")
  public String loginPage() {
    return "login";
  }
  @GetMapping("/register")
  public String registerPage() {
    return "register";
  }
  @PostMapping("/register")
  public String register(
      @RequestParam @NotBlank @Size(min = 3, max = 15) String username,
      @RequestParam @NotBlank @Size(max = 50) String displayName,
      @RequestParam @NotBlank @Email String email,
      @RequestParam @NotBlank @Size(min = 6) String password,
      RedirectAttributes redirectAttributes) {
    try {
      userService.register(username, displayName, email, password);
      redirectAttributes.addFlashAttribute("success", "Account Created Successfully! Please Log In!");
      return "redirect:/login";
    } catch (IllegalArgumentException e) {
      redirectAttributes.addFlashAttribute("error", e.getMessage());
      return "redirect:/register";
    }
  }
}