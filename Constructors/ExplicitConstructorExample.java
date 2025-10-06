package com.Constructors;

public class ExplicitConstructorExample {
public int i;
	public static void main(String[] args) {
		ExplicitConstructorExample e=new ExplicitConstructorExample(40);
		System.out.println(e.i);

	}
//	public ExplicitConstructorExample()
//	{
//		i=20;
//		System.out.println(i);
//	}
	
	public ExplicitConstructorExample(int a)
	{
		i=a;
	}

}
