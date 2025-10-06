package com.CSSSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectorExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\Livetech\\CoreJava\\Browsers\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		//tagname#idvalue
		WebElement userName=driver.findElement(By.cssSelector("#email"));
		userName.sendKeys("LiveTech");
		
		//Tagname.Classname
//		WebElement password=driver.findElement(By.cssSelector("input.inputtext"));
//		password.sendKeys("Livetech123@gmail.com");
		
		//Tagname[attribute=’value’]
		
		WebElement password=driver.findElement(By.cssSelector("input[placeholder='Password']"));
		password.sendKeys("Live");
		
		//Tagname.class[attribute=’value']
		WebElement login=driver.findElement(By.cssSelector("button._42ft[name='login']"));
		login.click();
	}

}
