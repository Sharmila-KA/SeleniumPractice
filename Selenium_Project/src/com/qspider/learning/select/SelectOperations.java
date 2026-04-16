package com.qspider.learning.select;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectOperations {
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
			
		System.out.println(sel.getFirstSelectedOption().getText()); 
		System.out.println();
		List<WebElement> text = sel.getAllSelectedOptions();
		
		for (WebElement web : text) {
			System.out.println(web.getText());
		}
		System.out.println();
		
	List<WebElement> option = sel.getOptions();
		
		for (WebElement web : option) {
			System.out.println(web.getText());
		}
				
		Thread.sleep(2000);	
		sel.deselectByVisibleText("Mens Cotton Jacket...");
		}
			
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		
		WebElement ele1 = driver.findElement(By.id("select3"));
		Select sel1 = new Select(ele1);
		sel1.getWrappedElement().click();
		sel1.getWrappedElement().sendKeys("Poland");
		System.out.println();
		System.out.println(sel1.getWrappedElement().getText());// to get all options
		Thread.sleep(2000);
		driver.quit();
		
	}

}
