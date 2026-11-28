package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Application {
    public static void main(String [] args) throws InterruptedException{
        WebDriver driver=new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        System.out.println("Application opened");
        driver.findElement(By.xpath("//*[@id=\"name\"]")).sendKeys("Harish");
        driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("harish12345@gmail.com");
        Thread.sleep(200);
        driver.findElement(By.xpath("//*[@id=\"phone\"]")).sendKeys("9678457809");
        driver.findElement(By.xpath("//*[@id=\"textarea\"]")).sendKeys("258/1, Kaliamman Street , Rajapalayam");
        WebElement s=driver.findElement(By.xpath("//*[@id=\"post-body-1307673142697428135\"]/div[3]/div[1]"));
        if(!s.isSelected()){
           s.click(); 
        }
        Thread.sleep(200);
        WebElement s1=driver.findElement(By.xpath("//*[@id=\"monday\"]"));
        if(!s1.isSelected()){
            s1.click();
        }
        WebElement s2=driver.findElement(By.xpath("//*[@id=\"wednesday\"]"));
        if(!s2.isSelected()){
            s2.click();
        }
        WebElement dropdownElement = driver.findElement(By.xpath("//*[@id=\"country\"]"));
        Select dropdown = new Select(dropdownElement);
        dropdown.selectByIndex(9);
       Select colors = new Select(driver.findElement(By.id("colors")));
       colors.selectByVisibleText("Green");
       Select animal =new Select(driver.findElement(By.id("animals")));
       animal.selectByVisibleText("Rabbit");
       driver.findElement(By.id("start-date")).sendKeys("20-11-2026");
       driver.findElement(By.id("end-date")).sendKeys("28-11-2026");
       driver.findElement(By.className("submit-btn")).click();
       driver.findElement(By.xpath("//*[@id=\"Wikipedia1_wikipedia-search-input\"]")).sendKeys("17");
       driver.findElement(By.xpath("//*[@id=\"Wikipedia1_wikipedia-search-form\"]/div/span[2]/span[2]/input")).click();
       System.out.println("Task 2 Completed");
    }
}
