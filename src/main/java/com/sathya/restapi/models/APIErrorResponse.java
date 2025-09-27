package com.sathya.restapi.models;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor 
public class APIErrorResponse {
	private String message;
	private LocalDateTime dataTime;
	private int statusCode;
	

}
