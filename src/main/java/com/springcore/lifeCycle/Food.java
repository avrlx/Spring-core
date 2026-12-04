package com.springcore.lifeCycle;

public class Food {
	private int price;

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public Food(int price) {
		super();
		this.price = price;
	}

	@Override
	public String toString() {
		return "Food [price=" + price + "]";
	}
	
	// Using init and destroy in config.xml
	public void start() {
		System.out.println("Start Eating");
	}
	public void end() {
		System.out.println("End Eating");
	}

	public Food() {
		super();
		// TODO Auto-generated constructor stub
	}

}
