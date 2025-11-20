package com.nt.exception;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ErrorResponse {

	private LocalDateTime ldt;
	private String msg;
	private String details;
	
	public ErrorResponse(LocalDateTime ldt, String msg, String details) {
		this.ldt = ldt;
		this.msg = msg;
		this.details = details;
	}
	
	//getter setter 
	
}
