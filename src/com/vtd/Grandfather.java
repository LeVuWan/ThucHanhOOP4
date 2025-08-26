package com.vtd;

public class Grandfather extends People {

	public Grandfather(String name, int dateYear, String gender, String fartherName) {
		super(name, dateYear, gender, fartherName);
	}

	protected void farming() {
		System.out.println("Farming.....");
	};
}
