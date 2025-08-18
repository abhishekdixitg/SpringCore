package com.springcore.autowire.annotations;

public class EmpAddress {

	private String city;
	private String state;

	public String getCity() {
		return city;
	}

	public String getState() {
		return state;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public void setState(String state) {
		this.state = state;
	}

	@Override
	public String toString() {
		return "EmpAddress [city=" + city + ", state=" + state + "]";
	}
}
