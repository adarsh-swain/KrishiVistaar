CREATE TABLE `govt_scheme_master` (
  `scheme_id` bigint NOT NULL AUTO_INCREMENT,
  `scheme_code` varchar(50) NOT NULL,
  `scheme_name` varchar(200) NOT NULL,
  `scheme_type` varchar(50) DEFAULT NULL,
  `ministry_department` varchar(150) DEFAULT NULL,
  `beneficiary_type` varchar(100) DEFAULT NULL,
  `eligibility_criteria` text,
  `subsidy_percentage` decimal(5,2) DEFAULT NULL,
  `max_benefit_amount` decimal(12,2) DEFAULT NULL,
  `applicable_crops` varchar(200) DEFAULT NULL,
  `application_url` varchar(255) DEFAULT NULL,
  `start_date` date DEFAULT NULL,
  `end_date` date DEFAULT NULL,
  `language_supported` varchar(100) DEFAULT NULL,
  `created_on` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`scheme_id`),
  UNIQUE KEY `scheme_code` (`scheme_code`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `users` (
  `user_id` bigint NOT NULL AUTO_INCREMENT,
  `full_name` varchar(100) NOT NULL,
  `mobile_number` varchar(15) NOT NULL,
  `email` varchar(100) NOT NULL,
  `password` varchar(255) NOT NULL,
  `village` varchar(100) DEFAULT NULL,
  `mandal` varchar(100) DEFAULT NULL,
  `district` varchar(100) DEFAULT NULL,
  `state` varchar(100) DEFAULT NULL,
  `pincode` varchar(10) DEFAULT NULL,
  `land_area` double DEFAULT NULL,
  `land_type` varchar(50) DEFAULT NULL,
  `soil_type` varchar(50) DEFAULT NULL,
  `primary_crop` varchar(50) DEFAULT NULL,
  `language_preference` varchar(20) DEFAULT NULL,
  `is_active` int DEFAULT NULL,
  `role` varchar(20) NOT NULL,
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `uk_users_email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

