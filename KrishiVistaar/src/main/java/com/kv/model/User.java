package com.kv.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

	private Long userId;

	// Personal Details
	private String fullName;
	private String mobileNumber;
	private String email;
	private String password;

	// Address & Location
	private String village;
	private String mandal;
	private String district;
	private String state;
	private String pincode;

	private Double landArea;
	private String landType;
	private String soilType;
	private String primaryCrop;

	private String languagePreference;
	private int isActive;
	private String role;

}
