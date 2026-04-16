package com.qspider.learning.select;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelect {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		
		WebElement ele = driver.findElement(By.id("select3"));
		
		Select sel = new Select(ele);
		sel.selectByIndex(1);
		Thread.sleep(2000);
		sel.selectByValue("Germany");
		Thread.sleep(2000);
		sel.selectByVisibleText("India");
		
		
//		sel.deselectByIndex(1);// it wont work for single select
		
		Thread.sleep(2000);
		driver.quit();
		
	}

}
