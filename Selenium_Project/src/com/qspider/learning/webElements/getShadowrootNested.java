package com.qspider.learning.webElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class getShadowrootNested {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/shadow/nested?sublist=2");
		
		SearchContext un = driver.findElement(By.xpath("//div[@class='shadowOuter']")).getShadowRoot();
		un.findElement(By.cssSelector("label[for='email']")).click();
		

	    Actions act = new Actions(driver);
	    act.sendKeys(Keys.TAB+"abc@gmail.com").perform();
	    
	    SearchContext pwd = driver.findElement(By.xpath("//div[@class='shadowOuter my-3']")).getShadowRoot();
	    pwd.findElement(By.cssSelector("label[for='password']")).click();
	    act.sendKeys(Keys.TAB+"abc@123").perform();
	    
	    
	    driver.findElement(By.xpath("//button[text()='Login']")).click();
	
		
		Thread.sleep(2000);
		driver.quit();
		
		
		
		
		
		
	}

}
