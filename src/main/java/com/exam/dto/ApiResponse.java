package com.exam.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class ApiResponse {

	public ApiResponse(String message, String status) {
		super();
		this.message = message;
		this.status = status;
		this.timestamp = LocalDateTime.now();
	}

	private String status;
	private String message;
	private LocalDateTime timestamp;

}
