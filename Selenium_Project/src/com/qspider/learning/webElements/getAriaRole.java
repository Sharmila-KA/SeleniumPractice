package com.qspider.learning.webElements;


import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class getAriaRole {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		@Nullable
		String aria = driver.findElement(By.name("email")).getAriaRole();//it return the type of component or element for ex: button,textbox,radiobutton
		System.out.println(aria);
		
		aria=driver.findElement(By.xpath("//span[text()='Forgotten password?']")).getAriaRole();
		System.out.println(aria);
		Thread.sleep(2000);
		driver.quit();
	}

}
