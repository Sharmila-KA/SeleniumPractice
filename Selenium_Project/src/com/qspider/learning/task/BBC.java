package com.qspider.learning.task;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;

public class BBC {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.bbc.com/");
		
		driver.findElement(By.xpath("(//a[text()='News'])[1]")).click();
		
		Actions act = new Actions(driver);
		WebElement ele = driver.findElement(By.xpath("(//h2[@data-testid='illinois-title'])[2]"));
		ScrollOrigin origin = ScrollOrigin.fromElement(ele);
		act.scrollFromOrigin(origin, 0, 200).perform();
		
//		List<WebElement> news = driver.findElements(By.xpath("//div[@data-testid='illinois-grid-10']/div"));
//		
//		for (WebElement webElement : news) {
//			
//			System.out.println(webElement.getText());
//			
//		}
//
	List<WebElement> news = driver.findElements(By.xpath("//div[@data-testid='illinois-grid-10']//h2"));
		
		for (WebElement webElement : news) {
			
			System.out.println(webElement.getText());
			
		}
		
		Thread.sleep(3000);
		driver.quit();
	}

}
