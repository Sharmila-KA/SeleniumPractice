package com.qspider.learning.mouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		
		Actions act = new Actions(driver);
		
		WebElement ele1 = driver.findElement(By.partialLinkText("ELECTRONICS"));
		act.moveToElement(ele1).perform();
		WebElement ele2 = driver.findElement(By.partialLinkText("COMPUTERS"));
		act.moveToLocation(ele2.getLocation().getX(),ele2.getLocation().getY()).pause(2000).perform();//pause() is to pause for a while it is not mandatory
		WebElement ele3 = driver.findElement(By.partialLinkText("BOOKS"));
//		act.moveByOffset(ele3.getLocation().getX(), ele3.getLocation().getY()).click().perform();
		
        act.click(ele3).perform();
		
		
		Thread.sleep(3000);
		driver.quit();
		
		
		
		
	}

}
