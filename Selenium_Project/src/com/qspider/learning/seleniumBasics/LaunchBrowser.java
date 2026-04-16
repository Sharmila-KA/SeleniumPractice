package com.qspider.learning.seleniumBasics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LaunchBrowser {
	public static void main(String[] args) {
//		ChromeDriver driver = new ChromeDriver();
//		EdgeDriver driver2 = new EdgeDriver();
		WebDriver driver = new ChromeDriver();
		driver = new EdgeDriver();
		driver.close();
	}

}
