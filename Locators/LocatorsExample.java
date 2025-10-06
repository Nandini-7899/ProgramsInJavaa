package com.Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsExample {

	public static void main(String[] args) {
		
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\Livetech\\CoreJava\\Browsers\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	//Method 1
	//driver.findElement(By.id("email")).sendKeys("8456777888");
	
	//Method 2
//	WebElement userName=driver.findElement(By.id("email"));
//	userName.sendKeys("Testing");
	
	//Method 3
//	String usernameProperty="Automation";
//	By userName=By.id("email");
//	WebElement user=driver.findElement(userName);
//	user.sendKeys(usernameProperty);
//	
//	WebElement password=driver.findElement(By.id("pass"));
//	password.sendKeys("Testing");
	
//	WebElement login=driver.findElement(By.id("u_0_5_F7"));
//	login.click();
	
	//name
	
//	WebElement user=driver.findElement(By.name("email"));
//	user.sendKeys("Core");
//	
//	WebElement obj=driver.findElement(By.name("pass"));
//	obj.sendKeys("Java");
//	
//	WebElement login=driver.findElement(By.name("login"));
//	login.click();
	
	//className
//	WebElement mobileNumber=driver.findElement(By.className("inputtext"));
//	mobileNumber.sendKeys("Selenium");
	
//	WebElement pass=driver.findElement(By.className("inputtext"));
//	pass.sendKeys("WebDriver");
	
	//linkText
//	WebElement forgot=driver.findElement(By.linkText("Forgotten password?"));
//	forgot.click();
//	WebElement forgot=driver.findElement(By.linkText("Forgotten"));
//	forgot.click();
	
//	WebElement forgot=driver.findElement(By.partialLinkText("Forgotten"));
//	forgot.click();
	
//	WebElement forgot=driver.findElement(By.partialLinkText("Forgotten password?"));
//	forgot.click();
//	WebElement forgot=driver.findElement(By.partialLinkText("?"));
//	forgot.click();

//	WebElement forgot=driver.findElement(By.partialLinkText("password?"));
//	forgot.click();
	
	//TagName
	
	//List<WebElement>links=driver.findElements(By.tagName("a"));
//	int numberOfLinks=links.size();
//	System.out.println(numberOfLinks);
	//System.out.println(links.size());
	
	//xpath
	
//WebElement userName=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[1]/div[1]/input"));
//userName.sendKeys("LiveTech Institute");
//
//WebElement password=driver.findElement(By.xpath("//*[@id=\"pass\"]"));
//password.sendKeys("Full Stack Testing");
	
//	WebElement user=driver.findElement(By.xpath("//input[@placeholder='Email address or phone number']"));
//	user.sendKeys("Core Java");
	
	//CSS Selector
	
	WebElement user=driver.findElement(By.cssSelector("#email"));
	user.sendKeys("Automation");
	
	WebElement pass=driver.findElement(By.cssSelector("input[id='pass']"));
	pass.sendKeys("Facebook");
	}

}
