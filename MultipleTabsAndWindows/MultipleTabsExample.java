package com.MultipleTabsAndWindows;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleTabsExample {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();

		driver.get("http://www.gmail.com");
		driver.manage().window().maximize();
		
		String parent=driver.getWindowHandle();
		System.out.println(parent);
		System.out.println(driver.getTitle());
		
		WebElement help=driver.findElement(By.linkText("Help"));
		help.click();
		
		Set<String>child=driver.getWindowHandles();
		System.out.println(child);
		System.out.println(driver.getTitle());
		
		if(parent.equals(child))
		{
			System.out.println("true");
		}
		else
		{
			System.out.println("false");
		}
		if(child.contains(parent))
		{
			System.out.println("true");
		}
		else
		{
			System.out.println("false");
		}
	}

}
