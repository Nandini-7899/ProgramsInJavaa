package com.AccessModifiers;

public class UDMExample {
	
	public void methodName1()
	{
		System.out.println("Manual Testing");
	}
	public void methodName2()
	{
		System.out.println("Core Java");
	}

	public static void main(String[] args) {
		
		UDMExample obj=new UDMExample();
		obj.methodName1();
		obj.methodName2();
		obj.methodName3();
		obj.methodName4();
		obj.methodName1();
		obj.methodName2();
		obj.methodName3();
		obj.methodName4();
		obj.methodName5();
		AccessModifiersExample obj1=new AccessModifiersExample();
		obj1.addition();
obj1.substraction();
		obj1.multiplication();
		obj1.division();

	}
	
	public void methodName3()
	{
		System.out.println("Automation Testing");
	}
	public void methodName4()
	{
	System.out.println("SQL");	
	}
	
	public void methodName5()
	{
		System.out.println("API Testing");
	}

}
