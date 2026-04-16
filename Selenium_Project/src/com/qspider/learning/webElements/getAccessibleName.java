package com.qspider.learning.webElements;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class getAccessibleName {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
	
		String accName = driver.findElement(By.name("email")).getAccessibleName();//it return the placeholder value
		System.out.println(accName);
		Thread.sleep(2000);
		driver.quit();
	}

}
