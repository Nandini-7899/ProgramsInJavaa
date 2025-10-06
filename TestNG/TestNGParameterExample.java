package com.TestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestNGParameterExample {

	@Test
	@Parameters({"username","password"})
	public void loginTest(String user,String pass)
	{
		System.out.println("Username"+user);
		System.out.println("password"+pass);
		ChromeDriver driver=new ChromeDriver();
		driver.get("http://127.0.0.1/orangehrm-4.2.0.1/symfony/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		
		WebElement userName=driver.findElement(By.id("txtUsername"));
		userName.sendKeys(user);
		WebElement password=driver.findElement(By.id("txtPassword"));
		password.sendKeys(pass);
		
		driver.findElement(By.id("btnLogin")).click();
	}
	
}
