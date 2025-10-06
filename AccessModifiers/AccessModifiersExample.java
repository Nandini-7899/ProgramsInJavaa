package com.AccessModifiers;

public class AccessModifiersExample {
	
	public void addition()
	{
		int a=20;
		int b=30;
		int c=a+b;
		System.out.println("The value of c after addition is:"+c);
	}

	protected void substraction()
	{
		int a=20;
		int b=30;
		int c=a-b;
		System.out.println("The value of c after substraction is:"+c);
	}
	public static void main(String[] args) {
		
		
		AccessModifiersExample a=new AccessModifiersExample();
		a.addition();
		a.substraction();
		a.multiplication();
		a.division();
		
		
	}
	protected void multiplication()
	{
		int a=20;
		int b=30;
		int c=a*b;
		System.out.println("The value of c after multiplicationis:"+c);
	}
	 void division()
	{
		int a=20;
		int b=30;
		int c=a/b;
		System.out.println("The value of c after division is:"+c);
	}

}
