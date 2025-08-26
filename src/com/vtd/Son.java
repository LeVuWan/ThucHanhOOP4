package com.vtd;

public class Son extends Farther {

	public Son(String name, int dateYear, String gender, String fartherName, String mole) {
		super(name, dateYear, gender, fartherName, mole);
	}

	protected void farming(String soilType) {
		System.out.println("Farming on " + soilType);
	}

	public void getYourMole() {
		System.out.println("Mole " + this.mole);
	}

	public void getDadsMole() {
		System.out.println("Mole " + super.mole);
	}
	
}
