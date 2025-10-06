package com.ValidatingAnApplication;

import org.openqa.selenium.chrome.ChromeDriver;

public class ValidationExample {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\Livetech\\CoreJava\\Browsers\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();

		String ExpectedResult="https://www.facebook.com/";
		System.out.println(ExpectedResult);

		String ActualResult=driver.getCurrentUrl();
		System.out.println(ActualResult);

		if(ExpectedResult.equals(ActualResult))
		{
			System.out.println("Both are same");
		}
		else
		{
			System.out.println("Both are not same");
		}


		if(ExpectedResult.equalsIgnoreCase(ActualResult))
		{
			System.out.println("Both are same");
		}
		else
		{
			System.out.println("Both are not same");
		}

		if(ActualResult.contains(ExpectedResult))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}






	}

}
