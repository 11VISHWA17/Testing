package com.selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class App 
{
    public static void main( String[] args ) throws InterruptedException
    {
        ChromeOptions options=new ChromeOptions();
        options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe"); // Don't Forget to cahnge the brave file location ok 
        options.addArguments("--start-maximized");
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.automationexercise.com/");
        System.out.println("Application Opened");
        Thread.sleep(200);
        driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a")).click();
        WebElement ss=driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[2]"));
        ss.sendKeys("Vi1711");
        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[3]")).sendKeys("vishwaananthiselva171112@gmail.com");
        Thread.sleep(200);
        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/button")).click();
        System.out.println("Sigin Completed");
       Thread.sleep(2000);
        WebElement us = driver.findElement(By.xpath("//*[@id=\"id_gender1\"]"));
        if (!us.isSelected()) {
            us.click();
        }
        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("madddy123@22");
        WebElement dropdownElement = driver.findElement(By.xpath("//*[@id=\"days\"]"));
        Select dropdown = new Select(dropdownElement);
        dropdown.selectByIndex(17);
        WebElement dropdownElement1=driver.findElement(By.xpath("//*[@id=\"months\"]"));
        Select dd=new Select( dropdownElement1);
        dd.selectByIndex(10);
        WebElement dde=driver.findElement(By.xpath("//*[@id=\"years\"]"));
        Select d=new Select(dde);
        d.selectByIndex(17);
        Thread.sleep(2000);
        System.out.println("Basic Details Completed");
        driver.findElement(By.xpath("//*[@id=\"first_name\"]")).sendKeys("Vishwa");
        driver.findElement(By.xpath("//*[@id=\"last_name\"]")).sendKeys("S");
        driver.findElement(By.xpath("//*[@id=\"address1\"]")).sendKeys("Vaithilingapuram");
        WebElement drop = driver.findElement(By.xpath("//*[@id=\"country\"]"));
        Select dr = new Select(drop);
        dr.selectByVisibleText("India");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"state\"]")).sendKeys("TamilNadu");
        driver.findElement(By.xpath("//*[@id=\"city\"]")).sendKeys("Srivilliputtur");
        driver.findElement(By.xpath("//*[@id=\"zipcode\"]")).sendKeys("626125");
        driver.findElement(By.xpath("//*[@id=\"mobile_number\"]")).sendKeys("9023781250");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div[1]/form/button")).click();
        Thread.sleep(2000);
        System.out.println("Account is Successfully created");
        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div/a")).click();
        driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[2]/a")).click();
        driver.findElement(By.xpath("//*[@id=\"search_product\"]")).sendKeys("Sky Blue");
        driver.findElement(By.xpath("//*[@id=\"submit_search\"]")).click();
        driver.findElement(By.xpath("/html/body/section[2]/div/div/div[2]/div/div[2]/div/div[1]/div[1]/a")).click();
        System.out.println("Product is put in Card");
// code for Pop up Meassage While Occurs in this process on 30/11/2026
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement viewCartLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='cartModal']//u[text()='View Cart']")));
        viewCartLink.click();
        driver.findElement(By.xpath("//*[@id=\"do_action\"]/div[1]/div/div/a")).click();
        driver.findElement(By.xpath("//*[@id=\"ordermsg\"]/textarea")).sendKeys("This Product is Very Good");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"cart_items\"]/div/div[7]/a")).click();
        System.out.println("Product is Successfully placed.");
        driver.findElement(By.xpath("//*[@id=\"payment-form\"]/div[1]/div/input")).sendKeys("State Bank of India");
        driver.findElement(By.xpath("//*[@id=\"payment-form\"]/div[2]/div/input")).sendKeys("043756781923");
        driver.findElement(By.xpath("//*[@id=\"payment-form\"]/div[3]/div[1]/input")).sendKeys("197");
        driver.findElement(By.xpath("//*[@id=\"payment-form\"]/div[3]/div[2]/input")).sendKeys("11");
        driver.findElement(By.xpath("//*[@id=\"payment-form\"]/div[3]/div[3]/input")).sendKeys("2026");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
        System.out.println("Payment is Finished and Conform the Order.");
        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div/a")).click();
        driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[5]/a")).click();
        driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div/a")).click();
        System.out.println("Finally Delete the Account");

    }
}
