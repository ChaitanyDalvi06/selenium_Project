package com.example;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo_3_Login {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://nirukti.org/");

        Thread.sleep(2000);
        
        // Handle CAPTCHA if present - check for captcha iframe
        try {
            List<WebElement> iframes = driver.findElements(By.tagName("iframe"));
            for (WebElement iframe : iframes) {
                String src = iframe.getAttribute("src");
                if (src != null && src.contains("recaptcha")) {
                    System.out.println("CAPTCHA detected. Please solve manually or integrate captcha solver service.");
                    Thread.sleep(5000);
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("No CAPTCHA detected or error checking: " + e.getMessage());
        }
        
        // Click Library link
        WebElement libraryLink = driver.findElement(By.cssSelector("a[href='/library']"));
        libraryLink.click();
        
        Thread.sleep(2000);
        System.out.println("Navigated to Library. Page title: " + driver.getTitle());
        
        // Click Ṛgvedasaṃhitā element
        WebElement rgvedaElement = driver.findElement(By.xpath("//span[contains(@class, 'text-xl') and contains(., 'Ṛgvedasaṃhitā')]"));
        rgvedaElement.click();
        
        Thread.sleep(2000);
        System.out.println("Opened Ṛgvedasaṃhitā. Page title: " + driver.getTitle());

        driver.quit();
    }
}

