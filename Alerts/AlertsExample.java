package com.Alerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsExample {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\Livetech\\CoreJava\\Browsers\\chromedriver.exe");
ChromeDriver driver=new ChromeDriver();
driver.get("https://omayo.blogspot.com/");
driver.manage().window().maximize();

WebElement alert1=driver.findElement(By.id("alert1"));
Thread.sleep(3000);
alert1.click();
Alert alertText=driver.switchTo().alert();
//alertText.accept();
//alertText.dismiss();
System.out.println(alertText.getText());
alertText.sendKeys("LiveTech");
}

}
