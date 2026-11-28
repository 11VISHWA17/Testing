package com.selenium;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class BrowserNavigation {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        System.out.println("Google Opened");
        driver.navigate().to("https://www.selenium.dev");
        System.out.println("Selenium Website Opened");
        driver.navigate().back();
        System.out.println("Backward Navigation");
        driver.navigate().forward();
        System.out.println("Forward Navigation");
        driver.navigate().refresh();
        System.out.println("Page Refreshed");
        //driver.quit();
    }
}