package com.codewithAakash.exception;

public class ResoureNotExpection extends RuntimeException {

	String resourceName;
	String fieldName;
	long fieldVale;
	public ResoureNotExpection(String resourceName, String fieldName, long fieldVale) {
		super(String.format("%s not found with %s:%s", resourceName,fieldName,fieldVale));
		this.resourceName = resourceName;
		this.fieldName = fieldName;
		this.fieldVale = fieldVale;
	}
	
}
