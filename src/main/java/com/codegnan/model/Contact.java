package com.codegnan.model;

public class Contact {
	private int Contact_Id;
	private String Name;
	private String PhoneNumber;
	private String email;
	private String address;

	
	
	public Contact() {
		super();
		
	}


	public Contact(int contact_Id, String name, String phoneNumber, String email, String address) {
		super();
		Contact_Id = contact_Id;
		Name = name;
		PhoneNumber = phoneNumber;
		this.email = email;
		this.address = address;
	}


	public int getContact_Id() {
		return Contact_Id;
	}


	public void setContact_Id(int contact_Id) {
		Contact_Id = contact_Id;
	}


	public String getName() {
		return Name;
	}


	public void setName(String name) {
		Name = name;
	}


	public String getPhoneNumber() {
		return PhoneNumber;
	}


	public void setPhoneNumber(String phoneNumber) {
		PhoneNumber = phoneNumber;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	

	@Override
	public String toString() {
//		return " Contact_Id=" + Contact_Id + ", Name=" + Name + ", PhoneNumber=" + PhoneNumber + ", email="
//				+ email + ", address=" + address + ", createdAt=" + createdAt + ", UpdatedAt=" + UpdatedAt + " ";
		return " " + Contact_Id + "-" + Name + "-" + PhoneNumber + "-"
		+ email +"-" + address + " ";
	}
}	
