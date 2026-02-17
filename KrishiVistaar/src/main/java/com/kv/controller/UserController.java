package com.kv.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.kv.model.User;
import com.kv.service.UserService;

@Controller
public class UserController {

	@Autowired
	private UserService userService;

	@GetMapping("/registration")
	public String register(Model model) {
		model.addAttribute("user", new User());
		return "user/userregister";
	}

	@PostMapping("/saveuser")
	public String saveUser(@ModelAttribute User user) {
		System.out.println("saveuser");
		userService.saveUser(user);
		return "user/login";
	}

	@GetMapping("/login")
	public String login() {
		return "user/login";
	}

	

}
