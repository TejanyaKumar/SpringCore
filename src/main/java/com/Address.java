package com;

public class Address {
	
	private int addressId;
	
	private String street;

	public Address() {
		
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	@Override
	public String toString() {
		return "Address [addressId=" + addressId + ", street=" + street + "]";
	}

}
