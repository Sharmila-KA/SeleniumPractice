package com.qspider.learning.chatGptTask;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Amazon {

    @Test
    public void amazonPage() throws IOException, InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        Actions act = new Actions(driver);

        // ── Step 1: Launch and search ──────────────────────────────────────────────
        driver.get("https://www.amazon.in/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Search Amazon.in']")))
            .sendKeys("Laptop" + Keys.ENTER);

        // ── Step 2: Apply price filter ₹30,000 – ₹60,000 ─────────────────────────
        // FIX: Use sendKeys() with exact values instead of unreliable pixel offsets
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement minSlider = driver.findElement(
            By.xpath("//input[contains(@id,'lower-bound-slider')]"));

        WebElement maxSlider = driver.findElement(
            By.xpath("//input[contains(@id,'upper-bound-slider')]"));

        // Set values (based on mapping)
        js.executeScript("arguments[0].value='77'; arguments[0].dispatchEvent(new Event('change'));", minSlider);

        js.executeScript("arguments[0].value='104'; arguments[0].dispatchEvent(new Event('change'));", maxSlider);

     // Capture old product
        WebElement oldProduct = driver.findElement(By.xpath("(//img[contains(@class,'s-image')])[1]"));

        // Apply JS slider here...

        // Wait until product list refreshes
        wait.until(ExpectedConditions.stalenessOf(oldProduct));

        // Now get new product
        WebElement firstProduct = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("(//img[contains(@class,'s-image')])[2]")));
      
         act.scrollToElement(firstProduct).perform();
        String parentId = driver.getWindowHandle();
        firstProduct.click();

        // ── Step 4: Switch to the new tab ─────────────────────────────────────────
        wait.until(d -> d.getWindowHandles().size() > 1);
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(parentId)) {
                driver.switchTo().window(window);
                break;
            }
        }

        // Wait for product page to load
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[@class='a-size-large product-title-word-break']")));

        // Capture product name and price from product detail page
        String proName = driver.findElement(
                By.xpath("//span[@class='a-size-large product-title-word-break']"))
            .getText().trim();

        String proPrice = driver.findElement(
                By.xpath("(//span[@class='a-price-whole'])[6]"))
            .getText().trim()
            .replaceAll("[^0-9]", "");  // strip ₹ and commas for clean comparison

        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//input[@name='submit.add-to-cart'])[2]")));
        act.scrollToElement(addToCartBtn).perform();
        addToCartBtn.click();

        // ── Step 6: Go to cart ─────────────────────────────────────────────────────
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("nav-cart"))).click();

        // FIX: Wait explicitly for cart items to load before reading text
        String cartPro = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("(//span[@class='a-truncate-cut'])[5]")))
            .getText().trim();

        String cartPrice = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[contains(@class,'a-price a-text-price sc-product-price')]")))
            .getText().trim()
            .split("\\.")[0]           // remove decimal part
            .replaceAll("[^0-9]", ""); // remove ₹ and commas  // strip ₹ and commas for clean comparison

        // ── Step 7: Validate product name and price ────────────────────────────────
        // FIX: Cart shows truncated title — use contains() instead of equalsIgnoreCase()
        String cleanCart = cartPro.replace("…", "").trim().toLowerCase();
        String cleanPro  = proName.toLowerCase();

        boolean nameMatch = cleanPro.contains(cleanCart);
                
        boolean priceMatch = proPrice.equals(cartPrice);

        System.out.println("Product page name  : " + proName);
        System.out.println("Cart name          : " + cartPro);
        System.out.println("Product page price : " + proPrice);
        System.out.println("Cart price         : " + cartPrice);
        System.out.println("Name match         : " + nameMatch);
        System.out.println("Price match        : " + priceMatch);

        // ── Step 8: Proceed to checkout ───────────────────────────────────────────
        // FIX: This entire step was missing in the original code
        WebElement proceedBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@name='proceedToRetailCheckout'] | //a[contains(@class,'checkout-button')]")));
        act.scrollToElement(proceedBtn).perform();
        proceedBtn.click();

        // ── Step 9: Capture screenshot ─────────────────────────────────────────────
        // FIX: Screenshot now always taken (not gated behind a condition that always fails)
        screenShot(driver, "amazonCart.png");

        // Assert after screenshot so the test still reports failure if needed
        Assert.assertTrue(nameMatch,
                "Product name mismatch!\nExpected (contains): " + proName + "\nActual: " + cartPro);
        Assert.assertTrue(priceMatch,
                "Product price mismatch!\nExpected: " + proPrice + "\nActual: " + cartPrice);

        driver.quit();
    }

    public void screenShot(WebDriver driver, String name) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File temp = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File("./Screenshots/" + name);
        dest.getParentFile().mkdirs();   // creates Screenshots/ folder if it doesn't exist
        FileHandler.copy(temp, dest);
        System.out.println("Screenshot saved to: " + dest.getAbsolutePath());
    }
}