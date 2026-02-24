package com.training.spring;

import org.springframework.beans.factory.annotation.Autowired;

import lombok.Data;

@Data
public class Person {
	private String firstName;
	private String lastName;
	private int age;
	@Autowired
	private Car car;
	public Person(String firstName, String lastName, int age) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
	}
	
	public Person(int age){
		this.age = age;
	}
	
	public String getPersondetails() {
		return "Name: " +this.firstName + car.getDetails() ;
	}
	

}
