package com.OOPS;

public class MethodOverriding1 {
public void add(int a,int b)
{
	System.out.println(a+b);
}
	
	
	public static void main(String[] args) {
		
		MethodOverriding1 obj1=new MethodOverriding1();
		obj1.add(30, 60);
		MethodOverriding obj=new MethodOverriding();
		obj.add(55, 65);
	}

}
