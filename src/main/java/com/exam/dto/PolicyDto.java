package com.exam.dto;

import java.time.LocalDate;

import com.exam.entities.PolicyType;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PolicyDto {

	@NotBlank(message = "Cannot be empty or blank")
	private String policyName;

	private PolicyType policyType;
	@NotBlank(message = "Cannot be empty or blank")
	private String policyOwner;
	@Min(value = 0, message = "Amount must be greater than 0")
	private Double premiumAmount;

	@NotNull
	private LocalDate startDate;
	@NotNull
	private LocalDate endDate;
	@NotBlank(message = "Cannot be empty or blank")
	private String policyHolderName;

	@JsonIgnore
	@AssertTrue(message = "Start date must be before end date")
	public boolean isValid() {
		return endDate.isAfter(startDate);
	}
}
