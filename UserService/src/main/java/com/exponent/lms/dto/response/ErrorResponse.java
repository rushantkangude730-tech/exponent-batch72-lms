package com.exponent.lms.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {
	
	public LocalDateTime timestamp;
	
	public int status;
	
	public String error;
	
	public String message;
	
	public String path;

}
