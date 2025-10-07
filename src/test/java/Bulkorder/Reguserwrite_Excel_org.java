package Bulkorder;
import com.github.javafaker.Faker;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Reguserwrite_Excel_org {

    public static void main(String[] args) throws IOException, InterruptedException {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless"); // Run in headless mode
        options.addArguments("--disable-gpu"); // Recommended for Windows

        WebDriver driver = new ChromeDriver(options);
        Faker faker = new Faker();

        String url = "https://demowebshop.tricentis.com/register";

        FileInputStream fis = new FileInputStream("C:\\Users\\202356\\OneDrive - RCG Global Services, Inc\\Automation_UnifiedFramework\\src\\test\\resources\\Bulk_Data.xlsx");
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheet("Sheet1");

        int rowIndex = 2;
        Row row;
        for (int i = 0; i <=2; i++) {
            driver.get(url);
            Thread.sleep(3000);
            driver.findElement(By.id("gender-male")).click();
            driver.findElement(By.id("FirstName")).sendKeys(faker.name().firstName());
            driver.findElement(By.id("LastName")).sendKeys(faker.name().lastName());

            String email = faker.internet().emailAddress();
            String password = faker.internet().password(7, 9);

            driver.findElement(By.id("Email")).sendKeys(email);
            driver.findElement(By.id("Password")).sendKeys(password);
            driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
            driver.findElement(By.id("register-button")).click();

            System.out.println("Registered: " + email + " | " + password);

            row = sheet.getRow(rowIndex);
            row.createCell(5).setCellValue(email);     // Column F
            row.createCell(6).setCellValue(password);  // Column G

            Thread.sleep(2000);
            rowIndex++;
        }

        fis.close(); // Close input stream after loop

        FileOutputStream fos = new FileOutputStream("C:\\Users\\202356\\OneDrive - RCG Global Services, Inc\\Automation_UnifiedFramework\\src\\test\\resources\\Bulk_Data.xlsx");
        workbook.write(fos);
        workbook.close(); // Close workbook after writing
        fos.close();

        System.out.println("Data written to columns F and G starting from row 3.");
        driver.quit();
    }

}