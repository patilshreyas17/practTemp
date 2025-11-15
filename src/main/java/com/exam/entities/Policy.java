package com.exam.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Policy {

//	1.	policyId – Long (Primary Key, Auto Increment)
//	2.	policyName – String (Not Null)
//	3.	policyType – Enum with values: LIFE, VEHICLE, HEALTH
//	4.	policyOwner – String (Not Null)
//	5.	premiumAmount – Double (Not Null)
//	6.	startDate – LocalDate (Not Null)
//	7.	endDate – LocalDate (Not Null)
//	8.	policyHolderName – String (Not Null)

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long policyId;
	@NotNull
	@Column(unique = true)
	private String policyName;
	@Enumerated(EnumType.STRING)
	private PolicyType policyType;
	@Column(nullable = false)
	private String policyOwner;

	private Double premiumAmount;

	private LocalDate startDate;
	private LocalDate endDate;
	@Column(nullable = false)
	private String policyHolderName;

}
