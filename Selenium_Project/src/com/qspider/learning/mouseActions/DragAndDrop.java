package com.qspider.learning.mouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://selenium08.blogspot.com/2020/01/drag-drop.html");
		
		Actions act = new Actions(driver);
		
		WebElement src = driver.findElement(By.id("draggable"));
		WebElement dest = driver.findElement(By.id("droppable"));
		
		Thread.sleep(3000);
//		act.dragAndDrop(src, dest).perform();
		
		act.clickAndHold(src).pause(2000).release(dest).perform();//pause is not mandatory
		
		driver.get("https://www.flipkart.com/womens-ethnic-sets/pr?sid=clo%2Ccfv%2Citg%2Ctys&param=5958&ctx=eyJjYXJkQ29udGV4dCI6eyJhdHRyaWJ1dGVzIjp7InRpdGxlIjp7Im11bHRpVmFsdWVkQXR0cmlidXRlIjp7ImtleSI6InRpdGxlIiwiaW5mZXJlbmNlVHlwZSI6IlRJVExFIiwidmFsdWVzIjpbIkt1cnRhIHNldHMiXSwidmFsdWVUeXBlIjoiTVVMVElfVkFMVUVEIn19fX19");
		WebElement src1 = driver.findElement(By.xpath("(//div[@class='G12X4V'])[2]"));
		act.dragAndDropBy(src1, 900, 0).perform();
		
	
		
		
		Thread.sleep(3000);
		driver.quit();
		
		
		
		
	}

}
