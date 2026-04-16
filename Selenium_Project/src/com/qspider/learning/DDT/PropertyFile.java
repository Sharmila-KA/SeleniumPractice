package com.qspider.learning.DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PropertyFile {
	public static void main(String[] args) throws IOException, InterruptedException {
		FileInputStream fi = new FileInputStream("./testData/login.properties");
		Properties pro = new Properties();
		pro.load(fi);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(pro.getProperty("url"));
		
		driver.findElement(By.id("Email")).sendKeys(pro.getProperty("username"));
		driver.findElement(By.id("Password")).sendKeys(pro.getProperty("password"));
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		
		Thread.sleep(3000);
		driver.quit();
		
		
	}

}
