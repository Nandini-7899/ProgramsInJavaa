package com.ClassObjectMethodProgram;

public class Students {
	
	//Variables
	//Methods
	static int a=10;
	
	int sid;
	String sname;
	String scourse;
	int sfee;
	public void methodName2()
	{
System.out.println(sid);
		
		System.out.println(sname);
		System.out.println(scourse);
		System.out.println(sfee);
	}
	

	public static void main(String[] args) {
		
		Students s=new Students();	
		s.sid=101;
		s.sname="nandini";
		s.scourse="Testing Tools";
		s.sfee=5000;
		s.methodName1();
		System.out.println(a);
		
		Students s1=new Students();	
		s1.sid=102;
		s1.sname="joshi";
		s1.scourse="Testing";
		s1.sfee=6000;
		s1.methodName2();
		s1.methodName2();
		s.methodName1();

	}

	public void methodName1()
	{
		System.out.println(sid);
		
		System.out.println(sname);
		System.out.println(scourse);
		System.out.println(sfee);
		
	}
	
		
	}
	
	
	

