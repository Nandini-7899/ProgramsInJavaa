package com.BrowserInteractionCommands;

import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserInteractionCommandsExample {

	public static void main(String[] args) throws InterruptedException {
System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\Livetech\\CoreJava\\Browsers\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.myntra.com/shop/men");
	driver.manage().window().maximize();
	
	String title=driver.getTitle();
	System.out.println(title);
	
	String url=driver.getCurrentUrl();
	System.out.println(url);
	
	String code=driver.getPageSource();
	System.out.println(code);
	
	driver.navigate().to("https://www.amazon.in/");
	
	driver.navigate().back();
	
	driver.navigate().forward();
	Thread.sleep(3000);
	driver.navigate().refresh();
	//driver.close();
	driver.quit();
	}
	

}
