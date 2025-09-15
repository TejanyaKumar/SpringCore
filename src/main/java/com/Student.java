package com;

public class Student {
	
	private int studentId;
	private String name;
	private Address address;
	
	public Student(){
		System.out.println("Student Object Created");
		
	}
	
	public Student(int studentId, String name, Address address) {
		super();
		this.studentId = studentId;
		this.name = name;
		this.address = address;
	}



	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", name=" + name + "]";
	}

	


}
