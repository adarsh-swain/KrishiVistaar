package com.kv.serviceimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kv.model.User;
import com.kv.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private DataSource dataSource;

	@Override
	public void saveUser(User user) {

		String sql = """
				INSERT INTO users (
				    full_name,
				    mobile_number,
				    email,
				    password,
				    village,
				    mandal,
				    district,
				    state,
				    pincode,
				    land_area,
				    land_type,
				    soil_type,
				    primary_crop,
				    language_preference,
				    role
				) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
				""";

		try (Connection con = dataSource.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, user.getFullName());
			ps.setString(2, user.getMobileNumber());
			ps.setString(3, user.getEmail());
			ps.setString(4, user.getPassword());
			ps.setString(5, user.getVillage());
			ps.setString(6, user.getMandal());
			ps.setString(7, user.getDistrict());
			ps.setString(8, user.getState());
			ps.setString(9, user.getPincode());
			ps.setDouble(10, user.getLandArea());
			ps.setString(11, user.getLandType());
			ps.setString(12, user.getSoilType());
			ps.setString(13, user.getPrimaryCrop());
			ps.setString(14, user.getLanguagePreference());
			ps.setString(15, user.getRole());

			ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error saving user", e);
		}
	}

}
