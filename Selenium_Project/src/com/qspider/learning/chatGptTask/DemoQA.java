package com.qspider.learning.chatGptTask;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoQA {
	
	@Test
	public void demo() throws InterruptedException
	{
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.get("https://demoqa.com/webtables");

		// 🔍 Search
		driver.findElement(By.id("searchBox")).sendKeys("Cierra");

		// 🖨️ Print row data
		List<WebElement> cols = driver.findElements(
		    By.xpath("//table//tr[td[1]='Cierra']/td"));

		System.out.println("===== RECORD =====");
		for (WebElement col : cols) {
		    System.out.print(col.getText() + " | ");
		}
		System.out.println();

		// ✏️ Click edit
		driver.findElement(
		    By.xpath("//table//tr[td[1]='Cierra']//span[@title='Edit']"))
		    .click();

		// 📝 Update salary
		WebElement salary = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(By.id("salary")));

		salary.clear();
		salary.sendKeys("50000");

		driver.findElement(By.id("submit")).click();

		// 🔍 Validate updated salary
		String updatedSalary = driver.findElement(
		    By.xpath("//table//tr[td[1]='Cierra']/td[5]"))
		    .getText();

		System.out.println("Updated Salary: " + updatedSalary);

		// ✅ Assertion
		Assert.assertEquals(updatedSalary, "50000");

		driver.quit();
		
		
	}

}
