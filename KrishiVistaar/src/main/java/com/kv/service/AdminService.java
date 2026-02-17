package com.kv.service;

import java.util.List;

import com.kv.model.AgriShop;
import com.kv.model.GovtScheme;
import com.kv.model.User;

public interface AdminService {

	public List<User> getAllFarmers();

	public void updateFarmerStatus(Long userId, int status) throws Exception;

	public List<GovtScheme> getAllGovtSchemes();
	
	public List<AgriShop> getAllShops();

}
