package com.springcore.autowire;

public class Employee {
	private EmpAddress address;

	public Employee(EmpAddress address) {
		super();
		this.address = address;
	}

	public EmpAddress getAddress() {
		return address;
	}

	public void setAddress(EmpAddress address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Employee [address=" + address + "]";
	}
}
