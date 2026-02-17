package com.kv.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AgriShop {

	private long shopId;
	private String shopName;
	private String ownerName;
	private String mobileNumber;
	private String email;
	private String shopType;
	private String address;
	private String village;
	private String mandal;
	private String district;
	private String state;
	private String pincode;
	private double latitude;
	private double longitude;
	private int isActive;

}
