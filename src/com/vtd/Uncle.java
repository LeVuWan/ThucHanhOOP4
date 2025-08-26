package com.vtd;

public class Uncle extends Grandfather implements Electrician{

	public Uncle(String name, int dateYear, String gender, String fartherName) {
		super(name, dateYear, gender, fartherName);
	}
	
	public void pigFarming() {
		System.out.println("Pig farming");
	}
	
	public void snoring() {		
		System.out.println("snoring");
	}
	
	@Override
    public void changeLightBulb() {
        System.out.println("Uncle: Changing light bulb...");
    }
}
