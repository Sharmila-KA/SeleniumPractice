package com.qspider.learning.webdriverMethods;

import java.util.Set;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage_Cookies {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.whatsapp.com/");
		
		Cookie co = new Cookie("wa_lang_pref", "en");
		driver.manage().deleteCookie(co);
		
		co = new Cookie("Added", "Sample");
		driver.manage().addCookie(co);
//		driver.manage().deleteCookieNamed("wa_csrf");
//		driver.manage().deleteAllCookies();
//		Thread.sleep(3000);
//		System.out.println(driver.manage().getCookieNamed("wa_csrf"));
//		System.out.println();
//		System.out.println(driver.manage().getCookieNamed("wa_lang_pref"));
//		System.out.println();
//		System.out.println(driver.manage().getCookieNamed("abc"));
//		System.out.println();
		Set<Cookie> allCookie = driver.manage().getCookies();
		for (Cookie cookie: allCookie) {
			System.out.println(cookie);
			
		}
		Thread.sleep(3000);
		driver.quit();
	}

}
