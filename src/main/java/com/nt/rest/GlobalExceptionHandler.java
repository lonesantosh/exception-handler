package com.nt.rest;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.nt.exception.ErrorResponse;
import com.nt.exception.ProductNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<?> handleProductNotFoundException(ProductNotFoundException exception){
		
		ErrorResponse response=new ErrorResponse(LocalDateTime.now(), exception.getMessage(), "Product is not available");
	return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
	}
	
	 @ExceptionHandler(IllegalArgumentException.class)
     public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex) {
         ErrorResponse error = new ErrorResponse(LocalDateTime.now(), ex.getMessage(),"Invalid input/out of range/Null pointer");
         return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
     }
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleAllException(Exception ex){
		
		ErrorResponse res=new ErrorResponse(LocalDateTime.now(),ex.getMessage(),"An unexpected error occurred.");
	return new ResponseEntity<>(res,HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
