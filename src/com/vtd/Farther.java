package com.vtd;

public class Farther extends Grandfather implements Carpenter {
	protected String mole = "Right";

	public Farther(String name, int dateYear, String gender, String fartherName, String mole) {
		super(name, dateYear, gender, fartherName);
		this.mole = mole;
	}

	public void woodSaw() {
		System.out.println("Wood saw");
	}

	public void makeTableAndChair() {
		System.out.println("Make table and chair");
	}

	public void chickenFarming() {
		System.out.println("Chicken farming");
	}

	protected void nosePicking() {
		System.out.println("Nose picking");
	}

	public void likeToEatAndDrink() {
		System.out.println("Like to eat and drink");
	}

	@Override
	public void sawWood() {
		System.out.println("Father: Sawing wood...");
	}

	public String getMole() {
		return mole;
	}

	public void setMole(String mole) {
		this.mole = mole;
	}
	
}
