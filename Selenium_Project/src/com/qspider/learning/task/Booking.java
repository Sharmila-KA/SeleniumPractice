package com.qspider.learning.task;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Booking {

    public static void main(String[] args) throws InterruptedException, IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 1. Open website
        driver.get("https://www.booking.com/");

        // 2. Close popup (if present)
        try {
            driver.findElement(By.xpath("//button[@aria-label='Dismiss sign-in info']")).click();
        } catch (Exception e) {
            System.out.println("Popup not displayed");
        }

        // 3. Enter Chennai
        WebElement search = driver.findElement(By.name("ss"));
        search.sendKeys("Chennai");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//li[contains(@class,'autocomplete')]")).click();

        // 4. Select dates
        driver.findElement(By.xpath("//span[@data-date='2026-03-26']")).click();
        driver.findElement(By.xpath("//span[@data-date='2026-03-30']")).click();

        // 5. Open guests section
        driver.findElement(By.xpath("//button[@data-testid='occupancy-config']")).click();

        // Increase people count (+1 → total 3)
        driver.findElement(By.xpath("(//button[@aria-label='Increase number of Adults'])[1]")).click();

        // 6. Click search
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(4000);

        // 7. Click "See availability"
        driver.findElement(By.xpath("(//span[text()='See availability'])[1]")).click();

        // 8. Switch to new tab
        String parent = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();

        for (String win : allWindows) {
            if (!win.equals(parent)) {
                driver.switchTo().window(win);
            }
        }

        Thread.sleep(4000);

        // 9. Select rooms (dropdown → 1)
        WebElement dropdown = driver.findElement(By.xpath("//select[contains(@class,'hprt-nos-select')]"));
        dropdown.click();
        dropdown.sendKeys("1");

        // 10. Click "I will reserve"
        driver.findElement(By.xpath("//span[contains(text(),'I will reserve')]")).click();

        Thread.sleep(4000);

        // 11. Screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;
        File temp = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File("./Screenshots/booking.png");
        FileHandler.copy(temp, dest);

        System.out.println("Screenshot taken successfully!");

        Thread.sleep(2000);
        driver.quit();
    }
}