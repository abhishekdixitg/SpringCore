package com.springcore;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class Calculator {

	private int var1;
	private int var2;

	public Calculator(double var1, double var2) {
		System.out.println("Inside constructor with double argument");
		this.var1 = (int) var1;
		this.var2 = (int) var2;
	}

	public Calculator(int var1, int var2) {
		System.out.println("Inside constructor with int argument");
		this.var1 = var1;
		this.var2 = var2;
	}

	public Calculator(String var1, String var2) {
		System.out.println("Inside constructor with String argument: " + "var1 " + var1 + " var2 " + var2);
		this.var1 = Integer.parseInt(var1);
		this.var2 = Integer.parseInt(var2);
	}

	@PreDestroy
	public void destroy() {
		System.out.println("Inside calculator destroy method");
	}

	public int getVar1() {
		return var1;
	}

	public int getVar2() {
		return var2;
	}

	@PostConstruct
	public void init() {
		System.out.println("Inside calculator init method");
	}

	public void setVar1(int var1) {
		this.var1 = var1;
	}

	public void setVar2(int var2) {
		this.var2 = var2;
	}

}
