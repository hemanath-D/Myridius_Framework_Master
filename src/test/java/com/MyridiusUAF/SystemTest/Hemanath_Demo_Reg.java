package com.MyridiusUAF.SystemTest;
//import org.openqa.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;


public class Hemanath_Demo_Reg {


    public static WebDriver driver;

    @BeforeSuite
    public void setupSuite() {
        // WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();


        driver.get("https://demowebshop.tricentis.com/");


        // Maximize the browser window
        driver.manage().window().maximize();


    }

    @Test
    public void tear() throws InterruptedException {
        driver.findElement(By.linkText("Register")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//input[@name='Gender'][1]")).click();
        driver.findElement(By.id("FirstName")).sendKeys("vinhce");
        driver.findElement(By.id("LastName")).sendKeys("dhahns");
        driver.findElement(By.id("Email")).sendKeys("4621@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("hdhdh27");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("hdhdh27");
        driver.findElement(By.id("register-button")).click();
        Thread.sleep(2000);
        WebElement resultElement = driver.findElement(By.className("result"));


        String actualText = resultElement.getText();


        String expectedText = "Your registration completed";

        // Validate
        if (actualText.equals(expectedText)) {
            System.out.println("Validation passed: Text is correct.");
        } else {
            System.out.println("Validation failed: Text is incorrect.");
        }


    }

    @AfterSuite
    public void teardown() {
        driver.quit();
    }
}
