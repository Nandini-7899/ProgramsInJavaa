package com.EditBox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EditBoxExample {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\Livetech\\CoreJava\\Browsers\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	
	WebElement userName=driver.findElement(By.id("email"));
	userName.sendKeys("livetech123@gmail.com");
	
	WebElement password=driver.findElement(By.id("pass"));
	password.sendKeys("Livetech123");
	Thread.sleep(3000);
//	password.clear();
//	password.sendKeys("Livetech123");
	
	String user=userName.getAttribute("value");
	System.out.println(user);
	
	String pass=password.getAttribute("value");
	System.out.println(pass);
	
	WebElement forgot=driver.findElement(By.linkText("Forgotten password?"));
	//forgot.click();
	
	String text=forgot.getText();
	System.out.println(text);
	
	String user1=userName.getAttribute("type");
	System.out.println(user1);
	
	
	String pass1=password.getAttribute("id");
	System.out.println(pass1);
	
	String obj=forgot.getAttribute("href");
	System.out.println(obj);
	}

}
