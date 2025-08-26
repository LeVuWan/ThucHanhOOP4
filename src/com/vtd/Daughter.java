package com.vtd;

final class Daughter extends Farther implements Monk {
	public Daughter(String name, int dateYear, String gender, String fartherName, String mole) {
		super(name, dateYear, gender, fartherName, mole);
	}

	private String mole = "left";

	public void getYourMole() {
		System.out.println("Mole " + this.mole);
	}

	public void getDadsMole() {
		System.out.println("Mole " + super.mole);
	}

	@Override
	public void chantingAllDay() {
		System.out.println("Chanting sutras all day.");
	}
}
