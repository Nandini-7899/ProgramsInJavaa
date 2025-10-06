package com.DataTypes;

public class CharacterExample {

	static char charVariable;
	public static void main(String[] args) {
		System.out.println("The default value of charVariable is:"+charVariable);
		charVariable='A';
		System.out.println("The actual value of charVariable is:"+charVariable);
	
	System.out.println((int)Character.SIZE/8+" Byte");
	System.out.println((int)Character.MIN_VALUE);
	System.out.println((int)Character.MAX_VALUE);
	
	}

}
