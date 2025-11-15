package com.exam.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exam.entities.Policy;
import com.exam.entities.PolicyType;

public interface PolicyRepository extends JpaRepository<Policy, Long> {

	public List<Policy> findAllByPolicyType(PolicyType policyType);

	public List<Policy> findAllByPremiumAmountGreaterThan(Double amDouble);

	public Policy findByPolicyName(String name);
}
