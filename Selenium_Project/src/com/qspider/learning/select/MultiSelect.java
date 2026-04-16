package com.qspider.learning.select;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelect {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		WebElement ele = driver.findElement(By.id("select-multiple-native"));
		Select sel = new Select(ele);
		if(sel.isMultiple()) {
		sel.selectByIndex(1);
		sel.selectByIndex(2);
		
		Thread.sleep(2000);
		sel.deselectAll();
		
		sel.selectByValue("Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops");
		sel.selectByValue("Mens Casual Premium Slim Fit T-Shirts ");
		
		Thread.sleep(2000);
		sel.deselectByValue("Mens Casual Premium Slim Fit T-Shirts ");
		
		sel.selectByVisibleText("Mens Cotton Jacket...");
		
		Thread.sleep(2000);	
		sel.deselectByVisibleText("Mens Cotton Jacket...");
		}
			
		Thread.sleep(2000);
		driver.quit();
		
	}

}
