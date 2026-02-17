package com.kv.serviceimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kv.model.AgriShop;
import com.kv.model.GovtScheme;
import com.kv.model.User;
import com.kv.service.AdminService;

@Service
public class AdminServiceImpl implements AdminService {

	@Autowired
	private DataSource dataSource;

	@Override
	public List<User> getAllFarmers() {
		List<User> farmers = new ArrayList<>();

		String sql = "SELECT user_id, full_name, mobile_number, email, village, mandal, district, state, pincode, land_area, land_type, soil_type, primary_crop, language_preference, is_active, role "
				+ "FROM users WHERE role = ?";

		try (Connection conn = dataSource.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, "FARMER");

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					User user = new User();
					user.setUserId(rs.getLong("user_id"));
					user.setFullName(rs.getString("full_name"));
					user.setMobileNumber(rs.getString("mobile_number"));
					user.setEmail(rs.getString("email"));
					user.setVillage(rs.getString("village"));
					user.setMandal(rs.getString("mandal"));
					user.setDistrict(rs.getString("district"));
					user.setState(rs.getString("state"));
					user.setPincode(rs.getString("pincode"));
					user.setLandArea(rs.getDouble("land_area"));
					user.setLandType(rs.getString("land_type"));
					user.setSoilType(rs.getString("soil_type"));
					user.setPrimaryCrop(rs.getString("primary_crop"));
					user.setLanguagePreference(rs.getString("language_preference"));
					user.setIsActive(rs.getInt("is_active"));
					user.setRole(rs.getString("role"));

					farmers.add(user);
				}
			}
		} catch (Exception e) {
			e.printStackTrace(); // replace with logger in production
		}

		return farmers;
	}

	@Override
	public void updateFarmerStatus(Long userId, int status) throws Exception {

		String sql = "UPDATE users SET is_active = ? WHERE user_id = ?";

		try (Connection conn = dataSource.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, status);
			ps.setLong(2, userId);
			ps.executeUpdate();
		}
	}

	@Override
	public List<GovtScheme> getAllGovtSchemes() {
		List<GovtScheme> list = new ArrayList<>();

		String sql = "SELECT * FROM govt_scheme_master ORDER BY created_on DESC";

		try (Connection con = dataSource.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				GovtScheme scheme = new GovtScheme();

				scheme.setSchemeId(rs.getLong("scheme_id"));
				scheme.setSchemeCode(rs.getString("scheme_code"));
				scheme.setSchemeName(rs.getString("scheme_name"));
				scheme.setSchemeType(rs.getString("scheme_type"));
				scheme.setMinistryDepartment(rs.getString("ministry_department"));
				scheme.setBeneficiaryType(rs.getString("beneficiary_type"));
				scheme.setEligibilityCriteria(rs.getString("eligibility_criteria"));
				scheme.setSubsidyPercentage(rs.getBigDecimal("subsidy_percentage"));
				scheme.setMaxBenefitAmount(rs.getBigDecimal("max_benefit_amount"));
				scheme.setApplicableCrops(rs.getString("applicable_crops"));
				scheme.setApplicationUrl(rs.getString("application_url"));
				scheme.setStartDate(rs.getDate("start_date"));
				scheme.setEndDate(rs.getDate("end_date"));
				scheme.setLanguageSupported(rs.getString("language_supported"));

				list.add(scheme);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public List<AgriShop> getAllShops() {
		List<AgriShop> list = new ArrayList<>();

		String sql = "SELECT * FROM agri_shop";

		try (Connection con = dataSource.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				AgriShop shop = new AgriShop();

				shop.setShopId(rs.getLong("shop_id"));
				shop.setShopName(rs.getString("shop_name"));
				shop.setOwnerName(rs.getString("owner_name"));
				shop.setMobileNumber(rs.getString("mobile_number"));
				shop.setEmail(rs.getString("email"));
				shop.setShopType(rs.getString("shop_type"));

				shop.setAddress(rs.getString("address"));
				shop.setVillage(rs.getString("village"));
				shop.setMandal(rs.getString("mandal"));
				shop.setDistrict(rs.getString("district"));
				shop.setState(rs.getString("state"));
				shop.setPincode(rs.getString("pincode"));

				shop.setLatitude(rs.getDouble("latitude"));
				shop.setLongitude(rs.getDouble("longitude"));

				list.add(shop);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

}
