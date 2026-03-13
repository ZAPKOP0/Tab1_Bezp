package pl.edu.upsanok.bezpieczenstwo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import pl.edu.upsanok.bezpieczenstwo.UserCredentialsService;

@Controller
@Profile({"v1", "v2", "v3"})
public class RegistrationController {

  @Autowired
  private UserCredentialsService<?> usersCredentialService;

  @PostMapping("/register")
  public String saveNewUser(
      @ModelAttribute NewUser user
  ) {
    usersCredentialService.register(user.username(), user.password());
    return "redirect:/login";
  }

  @GetMapping("/register")
  public String registerNewUser(
      Model model
  ) {
    model.addAttribute("user", NewUser.builder().build());
    return "register";
  }

  @GetMapping("/login")
  public String login() {
    return "login";
  }
}
