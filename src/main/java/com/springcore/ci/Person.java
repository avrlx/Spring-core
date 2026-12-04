package com.springcore.ci;

import java.util.List;

public class Person {
	private int personid;
	private String name;
	private Certi certi;
	private List<String> str;
	
	public Person(int personid,String name,Certi certi,List<String> str) {
		this.personid = personid;
		this.name = name;
		this.certi = certi;
		this.str = str;
		
	}

	@Override
	public String toString() {
		return "Person [personid=" + this.personid + ", name=" + this.name + ", certi=" + this.certi + ", str=" + this.str + "]";
	}
	
	
}
