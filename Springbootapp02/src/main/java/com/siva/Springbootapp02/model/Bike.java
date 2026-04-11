package com.siva.Springbootapp02.model;

public class Bike {
	
	private String model;
	private String name;
	private double price;
	
	
	
	public Bike(String model, String name, double price) {
		super();
		this.model = model;
		this.name = name;
		this.price = price;
	}



	public String getModel() {
		return model;
	}



	public void setModel(String model) {
		this.model = model;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public double getPrice() {
		return price;
	}



	public void setPrice(double price) {
		this.price = price;
	}
	
	
	
	
	

}
