package com.exam.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.exam.dto.ApiResponse;
import com.exam.dto.PolicyDto;
import com.exam.entities.Policy;
import com.exam.entities.PolicyType;
import com.exam.exceptions.InvalidPolicyTypeException;
import com.exam.exceptions.PolicyNotFoundException;
import com.exam.repository.PolicyRepository;

import lombok.AllArgsConstructor;

@Service
@Transactional

@AllArgsConstructor
public class PolicyServiceImpl implements PolicyService {
	@Override
	public List<PolicyDto> getAll() {
		return policyRepository.findAll().stream().map(e -> modelMapper.map(e, PolicyDto.class)).toList();

	}

	private PolicyRepository policyRepository;
	private ModelMapper modelMapper;

	@Override
	public PolicyDto addPolicy(PolicyDto dto) {
		policyRepository.save(modelMapper.map(dto, Policy.class));
		return dto;
	}

	@Override
	public List<PolicyDto> getByType(String type) {
		try {
			PolicyType p = PolicyType.valueOf(type.toUpperCase());
			if (p == PolicyType.LIFE) {
				return policyRepository.findAllByPolicyType(p).stream().map((e) -> {
					PolicyDto d = modelMapper.map(e, PolicyDto.class);
					d.setPremiumAmount(d.getPremiumAmount() * 1.15);
					return d;
				}).toList();
			} else {
				return policyRepository.findAllByPolicyType(p).stream().map(e -> modelMapper.map(e, PolicyDto.class))
						.toList();
			}
		} catch (Exception e) {
			throw new InvalidPolicyTypeException("NO Policy with name: " + type + " found");

		}

	}

	@Override
	public List<PolicyDto> getPolicyHigh() {
		return policyRepository.findAllByPremiumAmountGreaterThan(Double.valueOf(70000)).stream()
				.map(e -> modelMapper.map(e, PolicyDto.class)).toList();

	}

	@Override
	public ApiResponse deletePocy(Long id) {

		Policy p = policyRepository.findById(id)
				.orElseThrow(() -> new PolicyNotFoundException("No policy foudn with Id: " + id));
		policyRepository.delete(p);
		return new ApiResponse("Deleted policy with id: " + id, "Success");
	}

	@Override
	public PolicyDto getbyName(String name) {
		Policy p = policyRepository.findByPolicyName(name);
		if (!(p == null)) {
			return modelMapper.map(p, PolicyDto.class);
		}

		throw new PolicyNotFoundException("NO Policy with name: " + name + " exists!!");
	}

}
