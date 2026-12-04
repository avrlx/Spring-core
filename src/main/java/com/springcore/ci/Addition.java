package com.springcore.ci;

public class Addition {
	private int a;
	private int b;
	public Addition(int a, int b) {
		this.a = a;
		this.b = b;
		System.out.println("INT,INT");
		
	}
	public Addition(double a, double b) {
		this.a = (int)a;
		this.b = (int)b;
		System.out.println("DOUBLE,DOUBLE");
	}
	public Addition(String a , String b) {
		this.a = Integer.parseInt(a);
		this.b = Integer.parseInt(b);
		System.out.println("STRING,STRING");
	}
	
}
