package com.qspider.learning.webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getRect {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Rectangle rect = driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']")).getRect();
		System.out.println("Rect address: "+rect);
		System.out.println("X Position: "+rect.getX());
		System.out.println("Y Position: "+rect.getY());
		System.out.println("Height: "+rect.getHeight());
		System.out.println("Width: "+rect.getWidth());
		System.out.println("Dimension: "+rect.getDimension());
		System.out.println("Position: "+rect.getPoint());

		Thread.sleep(2000);
		driver.quit();
	}

}
