package com.TestNG;

import org.testng.annotations.Test;

public class TestNGEnabled {


@Test(enabled=false)
	public void deleteEmploye()
	{
		System.out.println("Delete Employe");
	}
@Test
public void addEmploye()
{
	System.out.println("ADD Employe");
}
@Test(enabled=false)
	public void updateEmploye()
	{
		System.out.println("Update Employe");
	}
@Test
	public void selectEmploye()
	{
		System.out.println("Select Employe");
	}
@Test(enabled=false)
	public void retrieveEmploye()
	{
		System.out.println("Retrieve Employe");
	}



}
