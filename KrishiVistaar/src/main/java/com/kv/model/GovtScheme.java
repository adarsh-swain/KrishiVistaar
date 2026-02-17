package com.kv.model;

import java.math.BigDecimal;
import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GovtScheme {

	private Long schemeId;
	private String schemeCode;
	private String schemeName;
	private String schemeType;
	private String ministryDepartment;
	private String beneficiaryType;
	private String eligibilityCriteria;
	private BigDecimal subsidyPercentage;
	private BigDecimal maxBenefitAmount;
	private String applicableCrops;
	private String applicationUrl;
	private Date startDate;
	private Date endDate;
	private String languageSupported;

}
