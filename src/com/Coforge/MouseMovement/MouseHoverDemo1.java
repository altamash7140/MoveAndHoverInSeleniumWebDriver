// 1. Use TestNG Framework 
// 2. User can choose any Browser based on his interest
// 3. URL should be https://www.spicejet.com
// 4. Move HandHover on Add-ons
// 5. Print content present in Add-ons
// 6. Click on Student Discount
// 7. As a tester observe Windows handle concept
// 8. Click on terms and conditions
// 9. Read the data 
// 10. Take Screen Shot wherever is required
// 11. Push the above code using gitBash
// 12. Run and validate through continuous integration and continuous deployment using jenkins

package com.Coforge.MouseMovement;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import library.Reusability;
import utility.Helper;

public class MouseHoverDemo1 {

    WebDriver driver;
    String url = "https://www.spicejet.com/";

    @Parameters("browser")
    @Test
    public void SpiceJetDemo(@Optional("GC") String browser) throws Exception {

       
        driver = Helper.startBrowser(browser);

        driver.get(url);

        Thread.sleep(6000);
        Reusability.capturedScreenShot(driver, "1. Launch SpiceJet");

        Actions action = new Actions(driver);

        action.moveToElement(driver.findElement(By.xpath("//div[contains(text(),'Add-ons')]"))).perform();
        Thread.sleep(2000);

        Reusability.capturedScreenShot(driver, "2. Hovering on Add-Ons");

       
        WebElement student = driver.findElement(By.xpath("//*[normalize-space()='Student Discount']"));
        WebElement addOnsMenu = student.findElement(By.xpath("./ancestor::div[1]"));

        List<WebElement> addOnsItems = addOnsMenu.findElements(By.xpath(".//a[normalize-space()!='']"));

        System.out.println("----- Only Add-ons Items -----");
        for (WebElement item : addOnsItems) {
            String txt = item.getText().trim();
            if (!txt.isEmpty()) {
                System.out.println(txt);
            }
        }
        System.out.println("------------------------------");

        // Click on Student Discount
        String parentWindow = driver.getWindowHandle();
        Set<String> beforeHandles = driver.getWindowHandles();

        student.click();
        Thread.sleep(4000);

        Reusability.capturedScreenShot(driver, "3. Click Student Discount");

        // Window handle concept
        Set<String> afterHandles = driver.getWindowHandles();

        if (afterHandles.size() > beforeHandles.size()) {
            for (String h : afterHandles) {
                if (!beforeHandles.contains(h)) {
                    driver.switchTo().window(h);
                    break;
                }
            }
        } else {
            driver.switchTo().window(parentWindow);
        }

        System.out.println("Current Window Title: " + driver.getTitle());

        // Click on terms and conditions 
        WebElement terms = driver.findElement(By.id("termsec2"));
        Set<String> beforeTermsHandles = driver.getWindowHandles();

        terms.click();
        Thread.sleep(4000);

        Reusability.capturedScreenShot(driver, "4. Click Terms and Conditions");

        // Switch if Terms opened new tab/window
        Set<String> afterTermsHandles = driver.getWindowHandles();
        if (afterTermsHandles.size() > beforeTermsHandles.size()) {
            for (String h : afterTermsHandles) {
                if (!beforeTermsHandles.contains(h)) {
                    driver.switchTo().window(h);
                    break;
                }
            }
        }

        // Read the data
        String termsText = driver.findElement(By.tagName("body")).getText().trim();

        System.out.println("----- Terms & Conditions (First 800 chars) -----");
        if (termsText.length() > 800) {
            System.out.println(termsText.substring(0, 800));
        } else {
            System.out.println(termsText);
        }
        System.out.println("------------------------------------------------");

        Reusability.capturedScreenShot(driver, "5. Terms Page Text");

       
        Helper.closeBrowser(driver);
    }
}