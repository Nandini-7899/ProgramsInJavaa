package com.MouseHoverActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOverExample {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\Livetech\\CoreJava\\Browsers\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("http://127.0.0.1/orangehrm-4.2.0.1/symfony/web/index.php/auth/login");
		driver.manage().window().maximize();
		WebElement userName=driver.findElement(By.id("txtUsername"));
		userName.sendKeys("JOSHI");
		WebElement password=driver.findElement(By.id("txtPassword"));
		password.sendKeys("Nandu@7899");
		driver.findElement(By.id("btnLogin")).click();

		WebElement pim=driver.findElement(By.id("menu_pim_viewPimModule"));
		Actions action=new Actions(driver);
		action.moveToElement(pim).build().perform();

		WebElement configuration=driver.findElement(By.id("menu_pim_Configuration"));
		Actions action1=new Actions(driver);
		action1.moveToElement(configuration).build().perform();
		Thread.sleep(5000);
		driver.findElement(By.id("menu_pim_configurePim")).click();

	}

}
