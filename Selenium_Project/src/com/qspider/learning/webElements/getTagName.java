package com.qspider.learning.webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getTagName {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		String tag = driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']")).getTagName();
		System.out.println(tag);

		Thread.sleep(2000);
		driver.quit();
	}

}
