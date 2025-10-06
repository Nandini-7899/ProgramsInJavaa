package com.VisibilityOfAnWebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VisibilityExample {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\Livetech\\CoreJava\\Browsers\\chromedriver.exe");	
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();

		WebElement userName=driver.findElement(By.id("username"));
		boolean displayed=userName.isDisplayed();
		System.out.println(displayed);
		userName.sendKeys("LiveTech");

		WebElement passWord=driver.findElement(By.id("password"));
		boolean enabled=passWord.isEnabled();
		System.out.println(enabled);
		passWord.sendKeys("LiveTech@123");

		WebElement remember=driver.findElement(By.id("rememberUn"));
		boolean selected=remember.isSelected();
		System.out.println(selected);
		Thread.sleep(5000);
		remember.click();
        boolean select=remember.isSelected();
		System.out.println(select);
	}

}
