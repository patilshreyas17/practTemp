package com.exam.service;

import java.util.List;

import com.exam.dto.ApiResponse;
import com.exam.dto.PolicyDto;

import jakarta.validation.Valid;

public interface PolicyService {

	PolicyDto addPolicy(@Valid PolicyDto dto);

	List<PolicyDto> getAll();

	List<PolicyDto> getByType(String type);

	List<PolicyDto> getPolicyHigh();

	ApiResponse deletePocy(Long id);

	PolicyDto getbyName(String name);

}
