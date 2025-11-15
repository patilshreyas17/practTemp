package com.exam.globalexceptionhandler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.exam.dto.ApiResponse;
import com.exam.exceptions.InvalidPolicyTypeException;
import com.exam.exceptions.PolicyNotFoundException;

import lombok.NoArgsConstructor;

@RestControllerAdvice

@NoArgsConstructor

public class GlobalExceptionHandler {

	@ExceptionHandler(PolicyNotFoundException.class)
	public ResponseEntity<?> PolicyNotFoundExceptionHandler(PolicyNotFoundException e) {

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Failed", e.getMessage()));
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> MethodArgumentNotValidExceptionHandler(MethodArgumentNotValidException e) {

		Map<String, String> errorsMap = new HashMap<>();

		e.getBindingResult().getFieldErrors().stream()
				.forEach(er -> errorsMap.put(er.getField(), er.getDefaultMessage()));

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorsMap);
	}

	@ExceptionHandler(InvalidPolicyTypeException.class)
	public ResponseEntity<?> InvalidPolicyTypeExceptionHnalder(InvalidPolicyTypeException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(e.getMessage(), "failed"));
	}

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<?> RuntimeExceptionHnadler(RuntimeException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(e.getMessage(), "failled"));
	}

}
