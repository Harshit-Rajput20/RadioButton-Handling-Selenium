package com.radioButton;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.utility.Helper;

public class RadioButtonHandling {
	
	public WebDriver  driver;
	
	
	@Test
	public void RadioButton() throws InterruptedException {
		
		driver = Helper.startBrowser("Edge");
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.xpath("//input[@id='male']")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("female")).click();
		Thread.sleep(3000);
		driver.quit();
	    	
		
		
	}
	

}
