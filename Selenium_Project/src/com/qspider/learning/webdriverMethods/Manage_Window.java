package com.qspider.learning.webdriverMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage_Window {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.whatsapp.com/");
		driver.manage().window().maximize();
//		driver.manage().window().minimize();
//		driver.manage().window().fullscreen();
		Dimension oldSize = driver.manage().window().getSize();
		System.out.println(oldSize);
		
		Dimension newSize = new Dimension(100, 100);
		driver.manage().window().setSize(newSize);
		
		
		Point oldPosition = driver.manage().window().getPosition();
		System.out.println(oldPosition);
		
//		Point newPosition = new Point(300, 0);
//		driver.manage().window().setPosition(newPosition);
		
		Point secNewPosition = new Point(300, 300);
		driver.manage().window().setPosition(secNewPosition);
		
		Thread.sleep(3000);
		driver.quit();
	}

}
