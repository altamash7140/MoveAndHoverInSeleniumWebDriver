package com.Coforge.MouseMovement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import library.Reusability;
import utility.Helper;

public class MouseMovement {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = Helper.startBrowser("GC");
		driver.manage().deleteAllCookies();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(5000);
		
		Reusability.capturedScreenShot(driver, "1. Launch TestAutomation");
		Thread.sleep(5000);
		
		Actions action =  new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//span[normalize-space()='Login or Signup']"))).click().build().perform();
		
		Thread.sleep(5000);
		
	}

}
