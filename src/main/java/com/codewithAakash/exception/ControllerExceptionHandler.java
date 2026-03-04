package com.codewithAakash.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.codewithAakash.playload.ApiResponse;

import org.springframework.web.bind.annotation.ExceptionHandler;


@RestControllerAdvice
public class ControllerExceptionHandler {
    @ExceptionHandler(ResoureNotExpection.class)
	public ResponseEntity<ApiResponse> resourseNotFoundException(ResoureNotExpection ex){
    	String msg=ex.getMessage();
    	ApiResponse api=new ApiResponse(msg,false);
		return new ResponseEntity<ApiResponse>(api,HttpStatus.NOT_FOUND) ;
    	
    }
}
