package com.Arrays;

public class MultiDimensionalArrayExample {

	public static void main(String[] args) {
		
		//datatype arrayname[row][column]=new datatype[size][size];

	String array1[][]=new String[2][2];
	
	//0,1 -->00,01,10,11
	//0,1,2-->00,01,10,11,20,21,22,02,12
	//0,1,2,3-->00,01,10,11,20,21,22,02,12,03,30,31,32,13,23,33
	
	array1[0][0]="Hyderabad";
	array1[0][1]="Telangana";
	array1[1][0]="Ameerpet";
	array1[1][1]="LiveTech";
	
	System.out.println(array1[0][0]);
	System.out.println(array1[0][1]);
	System.out.println(array1[1][0]);
	System.out.println(array1[1][1]);
	
	System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@");
	for(int i=0;i<2;i++)
	{
	for(int j=0;j<2;j++)
	{
		System.out.println(array1[i][j]);
	}
	}
	
	}

}
