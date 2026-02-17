package com.kv.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.kv.model.AgriShop;
import com.kv.model.GovtScheme;
import com.kv.model.User;
import com.kv.service.AdminService;

@Controller
public class AdminController {

	@Autowired
	private AdminService adminService;

	@GetMapping("/dashboard")
	public String dashboard() {
		return "admin/admindashboard";
	}

	@GetMapping("/farmerlist")
	public String farmers(Model model) {
		List<User> allFarmers = adminService.getAllFarmers();
		model.addAttribute("farmers", allFarmers);
		return "admin/farmerlist";
	}

	@PostMapping("/framerstatus")
	@ResponseBody
	public void updateFarmerStatus(@RequestParam("userId") Long userId, @RequestParam("status") int status)
			throws Exception {
		adminService.updateFarmerStatus(userId, status);
	}

	@GetMapping("/schemelist")
	public String schemelist(Model model) {
		List<GovtScheme> allGovtSchemes = adminService.getAllGovtSchemes();
		model.addAttribute("schemes", allGovtSchemes);
		return "admin/schemelist";
	}
	
	@GetMapping("/allshops")
	public String getallShop(Model model) {
		List<AgriShop> allShops = adminService.getAllShops();
		model.addAttribute("allShops",allShops);
		return "admin/shoplist";
	}

}
