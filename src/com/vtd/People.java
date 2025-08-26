package com.vtd;

public abstract class People {
	protected String name;
	protected int dateYear;
	protected String gender;
	protected String fartherName;

	public People(String name, int dateYear, String gender, String fatherName) {
		this.name = name;
		this.dateYear = dateYear;
		this.gender = gender;
		this.fartherName = fatherName;
	}
}
