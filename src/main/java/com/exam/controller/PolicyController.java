package com.exam.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exam.dto.PolicyDto;
import com.exam.service.PolicyService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController

@AllArgsConstructor
@RequestMapping("/policy")

public class PolicyController {

	private PolicyService policyService;

	@PostMapping
	public ResponseEntity<?> addPolicy(@Valid @RequestBody PolicyDto dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(policyService.addPolicy(dto));
	}

	@GetMapping
	public ResponseEntity<?> getAll() {
		return ResponseEntity.status(HttpStatus.OK).body(policyService.getAll());
	}

	@GetMapping("/type/{type}")
	public ResponseEntity<?> getByType(@PathVariable String type) {
		return ResponseEntity.status(HttpStatus.OK).body(policyService.getByType(type));
	}

	// policy/premium/high

	@GetMapping("/premium/high")
	public ResponseEntity<?> getPolicyHigh() {
		return ResponseEntity.status(HttpStatus.OK).body(policyService.getPolicyHigh());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deltePolicy(@PathVariable Long id) {
		return ResponseEntity.ok(policyService.deletePocy(id));
	}

	@GetMapping("/name/{name}")
	public ResponseEntity<?> getByName(@PathVariable String name) {
		return ResponseEntity.ok(policyService.getbyName(name));
	}

}
