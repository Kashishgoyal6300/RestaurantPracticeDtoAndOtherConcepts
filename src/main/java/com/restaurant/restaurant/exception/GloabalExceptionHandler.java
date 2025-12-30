package com.restaurant.restaurant.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.restaurant.restaurant.dto.ErrorResponse;

public class GloabalExceptionHandler {
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse>handleException(ResourceNotFoundException ex){
		ErrorResponse message= ErrorResponse.builder()
		.message(ex.getMessage())
		.status(HttpStatus.NOT_FOUND)
		.build();
		return new ResponseEntity<>(message,HttpStatus.NOT_FOUND);
	}
}
