package com.qspider.learning.Locators;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssSelector {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com");
	    driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("computer");
	    Thread.sleep(2000);
	    driver.findElement(By.cssSelector(".button-1")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.cssSelector("[value='Add to cart']")).click();
	    Thread.sleep(2000);
	
	    List<WebElement> cart = driver.findElements(By.cssSelector("a.ico-cart[href='/cart']"));
	    cart.get(0).click();
		
		
    
		Thread.sleep(2000);
		driver.quit();
	}

}
