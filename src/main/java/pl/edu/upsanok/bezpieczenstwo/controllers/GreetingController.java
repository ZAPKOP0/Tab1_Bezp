package pl.edu.upsanok.bezpieczenstwo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GreetingController {

  @GetMapping("/greetings")
  public String greeting() {
    return "greetings";
  }

}
