package com.springcore;

public class Person {
	private String personName;
	private String personAddress;

	public Person(String personName, String personAddress) {
		super();
		this.personName = personName;
		this.personAddress = personAddress;
	}

	@Override
	public String toString() {
		return "Person [personName=" + personName + ", personAddress=" + personAddress + "]";
	}
}
