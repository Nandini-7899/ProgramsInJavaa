package com.DoubleClick;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickExample {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\Livetech\\CoreJava\\Browsers\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
	driver.manage().window().maximize();
	driver.switchTo().frame("iframeResult"); 
	WebElement textBox1=driver.findElement(By.id("field1")); 
	textBox1.clear(); 
	textBox1.sendKeys("Livetech"); 
	Thread.sleep(3000); 
	WebElement textBox2=driver.findElement(By.id("field2")); 
	WebElement copyText=driver.findElement(By.xpath("//Button[text()='Copy Text']")); 
	Actions action=new Actions(driver); 
	action.moveToElement(copyText).doubleClick().build().perform();
	
	}

}
