package com.qspider.learning.keyboard;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keyboard {
	public static void main(String[] args) throws AWTException, IOException, InterruptedException {
		Robot r = new Robot();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
//		Runtime.getRuntime().exec("notepad");
		Thread.sleep(2000);
		r.keyPress(KeyEvent.VK_A);
		r.keyPress(KeyEvent.VK_A);
		r.keyPress(KeyEvent.VK_SHIFT);
		r.keyPress(KeyEvent.VK_A);
		r.keyRelease(KeyEvent.VK_SHIFT);
		
		Thread.sleep(3000);
		driver.quit();
		
		
		
	}
	

}
