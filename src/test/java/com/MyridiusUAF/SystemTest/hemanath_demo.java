package com.MyridiusUAF.SystemTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class hemanath_demo {
    public static WebDriver driver;
@Test
    public void title(){
    driver = new ChromeDriver();
    driver.get("https://rahulshettyacademy.com/client/#/auth/login");
    String tit=driver.getTitle();
    System.out.println(tit);

}



}
