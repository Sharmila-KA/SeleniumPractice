package com.qspider.learning.webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Clear {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.name("q"));
		ele.sendKeys("Books");
		Thread.sleep(2000);
		ele.clear();//all the time the clear won't work it work for only few text field		
		Thread.sleep(2000);
		driver.quit();
	}

}
