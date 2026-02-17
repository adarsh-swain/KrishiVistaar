package com.kv.serviceimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kv.model.AgriShop;
import com.kv.service.ShopService;

@Service
public class ShopServiceImpl implements ShopService {

	@Autowired
	private DataSource dataSource;

	@Override
	public String saveShop(AgriShop agriShop) {

		String sql = "INSERT INTO agri_shop (" + "shop_name, owner_name, mobile_number, email, shop_type, "
				+ "address, village, mandal, district, state, pincode, " + "latitude, longitude) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		try (Connection con = dataSource.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, agriShop.getShopName());
			ps.setString(2, agriShop.getOwnerName());
			ps.setString(3, agriShop.getMobileNumber());
			ps.setString(4, agriShop.getEmail());
			ps.setString(5, agriShop.getShopType());

			ps.setString(6, agriShop.getAddress());
			ps.setString(7, agriShop.getVillage());
			ps.setString(8, agriShop.getMandal());
			ps.setString(9, agriShop.getDistrict());
			ps.setString(10, agriShop.getState());
			ps.setString(11, agriShop.getPincode());

			ps.setDouble(12, agriShop.getLatitude());
			ps.setDouble(13, agriShop.getLongitude());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				return "Shop saved successfully";
			}

		} catch (Exception e) {
			e.printStackTrace();
			return "Error while saving shop";
		}

		return "Shop not saved";
	}

}
