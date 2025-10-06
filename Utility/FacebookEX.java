package com.Utility;

import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookEX {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		//System.out.println("Facebook Application Homepage is Launched Successfully");
Logs.info("Facebook Application Homepage is Launched Successfully");
	}

}
