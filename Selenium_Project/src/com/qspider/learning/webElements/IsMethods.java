package com.qspider.learning.webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsMethods {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		boolean dis = driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']")).isDisplayed();
		System.out.println("IsDisplayed: "+dis);
		
		WebElement ele = driver.findElement(By.id("pollanswers-1"));
		System.out.println("IsSelectedBefore: "+ele.isSelected());
		ele.click();
		System.out.println("IsSelectedAfter: "+ele.isSelected());
		
		WebElement enable = driver.findElement(By.id("newsletter-subscribe-button"));
		System.out.println("isEnabled: "+enable.isEnabled());
		
		Thread.sleep(2000);
		driver.quit();
	}

}
