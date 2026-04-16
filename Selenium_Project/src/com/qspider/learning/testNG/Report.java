package com.qspider.learning.testNG;


import org.testng.Reporter;
import org.testng.annotations.Test;

public class Report {
	
	
	@Test
	public void report() throws InterruptedException
	{
	     Reporter.log("Hello",false); 
	     Reporter.log("Hi",true); // we give true to print in console
	     
	}

}
