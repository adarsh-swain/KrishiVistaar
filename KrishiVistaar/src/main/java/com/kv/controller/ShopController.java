package com.kv.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.kv.model.AgriShop;
import com.kv.service.ShopService;

@Controller
public class ShopController {
	
	@Autowired
	private ShopService shopService;

	@GetMapping("/shopform")
	public String regshop(Model model) {
		model.addAttribute("agriShop", new AgriShop());
		return "shopowner/toolsshop";
	}
	
	
	@PostMapping("/saveshop")
	public String regShop(@ModelAttribute AgriShop agriShop) {
		shopService.saveShop(agriShop);
		return "shopowner/login";
	}
}
