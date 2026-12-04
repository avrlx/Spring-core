package com.springcore.lifeCycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Sweet {
	private int price;

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Sweet [price=" + price + "]";
	}

	public Sweet() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	@PostConstruct
	public void start() {
		System.out.println("Start Eating");
	}
	
	@PreDestroy
	public void end() {
		System.out.println("End Eating");
	}
}
