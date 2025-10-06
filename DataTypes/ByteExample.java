package com.DataTypes;

public class ByteExample {

	static Byte byteVariable;
	public static void main(String[] args) {
		System.out.println("The default value of Bytevariable is:"+byteVariable);
		byteVariable=127;
		System.out.println("The actual value of ByteVariable is:"+byteVariable);
	
	System.out.println(Byte.SIZE/8+" Byte");
	System.out.println(Byte.MIN_VALUE);
	System.out.println(Byte.MAX_VALUE);
	
	}

}
