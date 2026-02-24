package com.training.spring;

import lombok.Data;

@Data
public class Car {
	private String make;
	private String model;
	private int year;
	public Car(String make, String model, int year) {
		super();
		this.make = make;
		this.model = model;
		this.year = year;
	}
	
	public String getDetails() {
		return " Make:"+this.make+" Model :"+this.model+" year: "+this.year;
	}

}
