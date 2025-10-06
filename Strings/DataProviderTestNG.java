package com.Strings;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTestNG {
	
	
	
	@DataProvider(name="logindata")
	public Object[][] getdata(){
	return new Object[][] {
		{"JOSHI","Laddu"},
		{"Laddu","Nandu@7899"},
		{"Laddu","Nani"},
		{"JOSHI","Nandu@7899"}
		
	};
		
	
	}
	@Test(dataProvider="logindata")
	public void LoginTest(String username, String password)
		{
		System.out.println("Username"+username+" "+"Password"+password);
			
		ChromeDriver driver=new ChromeDriver();
		driver.get("http://127.0.0.1/orangehrm-4.2.0.1/symfony/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		
		WebElement userName=driver.findElement(By.id("txtUsername"));
		userName.sendKeys(username);
		WebElement Password=driver.findElement(By.id("txtPassword"));
		Password.sendKeys(password);
		
		driver.findElement(By.id("btnLogin")).click();
		
		
		
		}
	}


