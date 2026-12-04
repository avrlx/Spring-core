package com.springcore;

public class Student {
	private String Name;
	private int Id;
	private String Address;
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Student(String name, int id, String address) {
		super();
		Name = name;
		Id = id;
		Address = address;
	}
	@Override
	public String toString() {
		return "Student [Name=" + Name + ", Id=" + Id + ", Address=" + Address + "]";
	}
	
}
