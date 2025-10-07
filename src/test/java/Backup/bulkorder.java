package Backup;

import com.github.javafaker.Faker;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;


public class bulkorder {

    @Test(priority = 1)
    public static void test1() throws InterruptedException, IOException {

        String excelFilePath = "C:\\Users\\202356\\OneDrive - RCG Global Services, Inc\\Automation_UnifiedFramework\\src\\test\\resources\\POC_data_sheet_v1.1.xlsx";
        String sheetName = "Bulk orders";

        FileInputStream file = new FileInputStream(excelFilePath);
        Workbook workbook = new XSSFWorkbook(file);
        Sheet sheet = workbook.getSheet(sheetName);

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Row row;
        int rowIndex = 2;

        for (int i = 2; i <= 3; i++) {
            row = sheet.getRow(i);

//                        String email = row.getCell(5).getStringCellValue();     // Column F
//                        String password = row.getCell(6).getStringCellValue();  // Column G

            if (row.getCell(5) != null && row.getCell(6) != null) {
                String email = row.getCell(5).getStringCellValue();
                String password = row.getCell(6).getStringCellValue();
                // proceed with login


                driver.get("https://demowebshop.tricentis.com/login");
                driver.manage().window().maximize();
                Thread.sleep(2000);

                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("document.body.style.zoom='80%'");
                Thread.sleep(2000);

                driver.findElement(By.id("Email")).sendKeys("hi" + email);
                driver.findElement(By.id("Password")).sendKeys(password);
                driver.findElement(By.className("login-button")).click();
                // driver.manage().deleteAllCookies();
                Thread.sleep(2000);

                System.out.println("Login attempted for: " + email);


                // Get all product title elements
                // List<WebElement> products = driver.findElements(By.xpath("//h2[@class='product-title']"));
                //System.out.println(products.size());

// Track previously selected index
                int previousIndex = -1;


                wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//h2[@class='product-title']")));

                List<WebElement> allProducts = driver.findElements(By.xpath("//h2[@class='product-title']"));

// Skip the first product (index 0)
                List<WebElement> products = allProducts.subList(1, allProducts.size());

// Now you can randomly pick from this list
                Random rand = new Random();
                int randomIndex;

                do {
                    randomIndex = rand.nextInt(products.size());
                } while (randomIndex == previousIndex && products.size() > 1);

                previousIndex = randomIndex;
                WebElement randomProduct = products.get(randomIndex);

// Click the product
                randomProduct.click();


                WebElement productNameElement = driver.findElement(By.xpath("//div[@class='product-name']/h1[@itemprop='name']"));
                String productText = productNameElement.getText();
                System.out.println("Product Name: " + productText);


                if (productText.equals("$25 Virtual Gift Card")) {
                    driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Myridius");
                    driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys(email);
                } else if (productText.equals("Build your own computer")) {
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("product_attribute_16_3_6_18"))).click();
                } else if (productText.equals("Simple Computer")) {
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("product_attribute_75_5_31_96"))).click();
                } else {
                    System.out.println("hi");
                }

                // Wait for page to load

                // Thread.sleep(2000);


                // Click "Add to cart" button
                WebElement addToCartButton = driver.findElement(By.xpath("//input[@value='Add to cart'][1]"));
                addToCartButton.click();

                System.out.println("Added product to cart: ");
                //driver.navigate().back();

//                                driver.findElement(By.xpath("//a[@class='ico-cart']")).click();
//                                 driver.findElement((By.xpath("//select[@id='CountryId']"))).click();
//                                Thread.sleep(2000);
//                                 driver.findElement(By.xpath("//select[@id='CountryId']/option[text()='United States']")).click();

                // Wait for cart update
//                                Thread.sleep(3000);
//
                // Go back to home page


                // Wait before next iteration


                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='ico-cart']"))).click();
                //Thread.sleep(4000);

                try {
                    // Try to wait for the CountryId dropdown to be visible
                    WebElement countryDropdown = wait.until(
                            ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='CountryId']"))
                    );
                    countryDropdown.click();

                    // Select "United States" from the dropdown
                    WebElement usOption = driver.findElement(By.xpath("//select[@id='CountryId']/option[text()='United States']"));
                    usOption.click();
                    WebElement termsCheckbox = driver.findElement(By.id("termsofservice"));
                    termsCheckbox.click();

                } catch (Exception e) {
                    // If the dropdown is not visible within the timeout, click the terms of service checkbox
                    WebElement termsCheckbox = driver.findElement(By.id("termsofservice"));
                    termsCheckbox.click();
                }


                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout"))).click();
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='BillingNewAddress_CountryId']"))).click();
                //driver.findElement(By.xpath("//select[@id='BillingNewAddress_CountryId']")).click();


                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='BillingNewAddress_CountryId']/option[text()='United States']"))).click();
                Faker faker = new Faker();
                String address = faker.address().fullAddress();
                String phoneNumber = faker.phoneNumber().cellPhone();
                String city = faker.address().city();

                String postalCode = faker.address().zipCode();

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("BillingNewAddress_City"))).sendKeys(city);
                driver.findElement(By.id("BillingNewAddress_Address1")).sendKeys(address);
                driver.findElement(By.id("BillingNewAddress_ZipPostalCode")).sendKeys(postalCode);
                driver.findElement(By.id("BillingNewAddress_PhoneNumber")).sendKeys(phoneNumber);

                //Billing Address 1st Continue Button
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@title='Continue' and @value='Continue'][1]"))).click();

                //Shipping address 2nd continue button
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div//input[@onclick='Shipping.save()' and @value='Continue'])"))).click();

                //shipping method 3rd continue button
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div//input[@class='button-1 shipping-method-next-step-button' and @value='Continue'])"))).click();

                //payment method 4th continue button
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div//input[@class='button-1 payment-method-next-step-button' and @value='Continue'])"))).click();

                //payment information 5th continue button
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div//input[@class='button-1 payment-info-next-step-button' and @value='Continue'])"))).click();

                //confirm
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div//input[@class='button-1 confirm-order-next-step-button' and @value='Confirm'])"))).click();

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Click here for order details')]"))).click();

                // Locate the element containing the order number
                WebElement orderElement = driver.findElement(By.cssSelector("div.order-number strong"));

                // Extract the text
                String orderText = orderElement.getText(); // e.g., "Order #2113567"

                // Use regex to extract just the number
                String orderNumber = orderText.replaceAll("[^\\d]", "");

                // Print or use the order number
                System.out.println("Order Number: " + orderNumber);


                WebElement oneproductname = driver.findElement(By.xpath("//td[@class='a-left name']//a"));

// Store texts into separate strings
                String singleproduct = oneproductname.getText();


                // Locate the shipping info section
                WebElement shippingInfo = driver.findElement(By.className("shipping-info"));

// List of class names to capture
                String[] fields = {"name", "email", "phone", "fax", "address1", "city-state-zip ", "country"};

// StringBuilder to store the result line by line
                StringBuilder result = new StringBuilder();

                for (String field : fields) {
                    // WebElement element = shippingInfo.findElement(By.className(field));
                    WebElement element = shippingInfo.findElement(By.cssSelector("." + field.trim().replace(" ", ".")));
                    String text = element.getText().trim();
                    result.append(text).append("\n"); // Add each field on a new line
                }

// Final string with each field on a separate line
                String capturedText = result.toString();
                System.out.println(capturedText);
// -----------------------------------------------------------------------------------------------------


                row = sheet.getRow(rowIndex);
//                            if (row == null) {
//                                row = sheet.createRow(rowIndex);  // Only create if it doesn't exist
//                            }

//
               //  row.createCell(5).setCellValue(email);     // Column F
                //row.createCell(6).setCellValue(password);  // Column G

                Cell cellH = row.createCell(7);
                cellH.setCellValue(capturedText);

                CellStyle style = workbook.createCellStyle();
                style.setWrapText(true);
                cellH.setCellStyle(style);

                row.setHeightInPoints(150);
                sheet.setColumnWidth(7, 10000);  // Column H

                row.createCell(8).setCellValue(orderNumber);  // Column I

                row.createCell(9).setCellValue(singleproduct);//J


                String currentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                row.createCell(11).setCellValue(currentDate);

                String currentTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));


                row.createCell(12).setCellValue(currentTime);
//                            row.createCell(5).setCellValue(email);     // Column F
//                            row.createCell(6).setCellValue(password);


// ✅ Move to the next row after processing the current one
                rowIndex++;


            }
        }

        driver.quit();
        // workbook.close();
        file.close();

        // Save changes to Excel
        FileOutputStream outFile = new FileOutputStream("C:\\Users\\202356\\OneDrive - RCG Global Services, Inc\\Automation_UnifiedFramework\\src\\test\\resources\\POC_data_sheet_v1.1.xlsx");
        workbook.write(outFile);
        outFile.close();
        workbook.close();

    }
}

   /* @Test(priority = 2)
    public static void test2() throws InterruptedException, IOException {


        String excelFilePath = "C:\\Users\\202356\\OneDrive - RCG Global Services, Inc\\Automation_UnifiedFramework\\src\\test\\resources\\POC_data_sheet_v1.1.xlsx";
        String sheetName = "Bulk orders";

        FileInputStream file = new FileInputStream(excelFilePath);
        Workbook workbook = new XSSFWorkbook(file);
        Sheet sheet = workbook.getSheet(sheetName);

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Row row;
        int rowIndex = 4;

        for (int i = 4; i <= 5; i++) {
            row = sheet.getRow(i);

//                        String email = row.getCell(5).getStringCellValue();     // Column F
//                        String password = row.getCell(6).getStringCellValue();  // Column G

            if (row.getCell(5) != null && row.getCell(6) != null) {
                String email = row.getCell(5).getStringCellValue();
                String password = row.getCell(6).getStringCellValue();
                // proceed with login


                driver.get("https://demowebshop.tricentis.com/login");
                driver.manage().window().maximize();
                Thread.sleep(2000);

                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("document.body.style.zoom='80%'");
                Thread.sleep(2000);

                driver.findElement(By.id("Email")).sendKeys("hi"+email);
                driver.findElement(By.id("Password")).sendKeys(password);
                driver.findElement(By.className("login-button")).click();
                // driver.manage().deleteAllCookies();
                Thread.sleep(2000);

                System.out.println("Login attempted for: " + email);


                // Get all product title elements
                // List<WebElement> products = driver.findElements(By.xpath("//h2[@class='product-title']"));
                //System.out.println(products.size());

// Track previously selected index
                int previousIndex = -1;

                for (int j = 0; j < 2; j++) {

                    wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//h2[@class='product-title']")));

                    List<WebElement> products = driver.findElements(By.xpath("//h2[@class='product-title']"));
                    // Pick a random product

                    Random rand = new Random();
                    int randomIndex;

                    // Ensure a different product is selected
                    do {
                        randomIndex = rand.nextInt(products.size());
                    } while (randomIndex == previousIndex && products.size() > 1);

                    previousIndex = randomIndex;
                    WebElement randomProduct = products.get(randomIndex);

                    // Click the product
                    randomProduct.click();

                    WebElement productNameElement = driver.findElement(By.xpath("//div[@class='product-name']/h1[@itemprop='name']"));
                    String productText = productNameElement.getText();
                    System.out.println("Product Name: " + productText);


                    if (productText.equals("$25 Virtual Gift Card")) {
                        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Myridius");
                        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys(email);
                    } else if (productText.equals("Build your own computer")) {
                        driver.findElement(By.id("product_attribute_16_3_6_18")).click();
                    } else if (productText.equals("Simple Computer")) {
                        driver.findElement(By.id("product_attribute_75_5_31_96")).click();
                    } else {
                        System.out.println("hi");
                    }

                    // Wait for page to load

                    Thread.sleep(2000);


                    // Click "Add to cart" button
                    WebElement addToCartButton = driver.findElement(By.xpath("//input[@value='Add to cart'][1]"));
                    addToCartButton.click();

                    System.out.println("Added product to cart: ");
                    driver.navigate().back();

//                                driver.findElement(By.xpath("//a[@class='ico-cart']")).click();
//                                 driver.findElement((By.xpath("//select[@id='CountryId']"))).click();
//                                Thread.sleep(2000);
//                                 driver.findElement(By.xpath("//select[@id='CountryId']/option[text()='United States']")).click();

                    // Wait for cart update
//                                Thread.sleep(3000);
//
                    // Go back to home page


                    // Wait before next iteration
                    Thread.sleep(2000);


                }

                driver.findElement(By.xpath("//a[@class='ico-cart']")).click();
                //Thread.sleep(4000);

                try {
                    // Try to wait for the CountryId dropdown to be visible
                    WebElement countryDropdown = wait.until(
                            ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='CountryId']"))
                    );
                    countryDropdown.click();

                    // Select "United States" from the dropdown
                    WebElement usOption = driver.findElement(By.xpath("//select[@id='CountryId']/option[text()='United States']"));
                    usOption.click();
                    WebElement termsCheckbox = driver.findElement(By.id("termsofservice"));
                    termsCheckbox.click();

                } catch (Exception e) {
                    // If the dropdown is not visible within the timeout, click the terms of service checkbox
                    WebElement termsCheckbox = driver.findElement(By.id("termsofservice"));
                    termsCheckbox.click();
                }

                Thread.sleep(4000);
                driver.findElement(By.id("checkout")).click();
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='BillingNewAddress_CountryId']"))).click();
                //driver.findElement(By.xpath("//select[@id='BillingNewAddress_CountryId']")).click();
                Thread.sleep(2000);

                driver.findElement(By.xpath("//select[@id='BillingNewAddress_CountryId']/option[text()='United States']")).click();
                Faker faker = new Faker();
                String address = faker.address().fullAddress();
                String phoneNumber = faker.phoneNumber().cellPhone();
                String city = faker.address().city();

                String postalCode = faker.address().zipCode();

                driver.findElement(By.id("BillingNewAddress_City")).sendKeys(city);
                driver.findElement(By.id("BillingNewAddress_Address1")).sendKeys(address);
                driver.findElement(By.id("BillingNewAddress_ZipPostalCode")).sendKeys(postalCode);
                driver.findElement(By.id("BillingNewAddress_PhoneNumber")).sendKeys(phoneNumber);
                Thread.sleep(3000);
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@title='Continue' and @value='Continue'][1]"))).click();
                //Shipping address

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div//input[@class='button-1 new-address-next-step-button' and @value='Continue'])[2]"))).click();
                //shipping method

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div//input[@class='button-1 shipping-method-next-step-button' and @value='Continue'])"))).click();

                //payment method
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div//input[@class='button-1 payment-method-next-step-button' and @value='Continue'])"))).click();

                //payment information
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div//input[@class='button-1 payment-info-next-step-button' and @value='Continue'])"))).click();

                //confirm
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div//input[@class='button-1 confirm-order-next-step-button' and @value='Confirm'])"))).click();

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Click here for order details')]"))).click();

                // Locate the element containing the order number
                WebElement orderElement = driver.findElement(By.cssSelector("div.order-number strong"));

                // Extract the text
                String orderText = orderElement.getText(); // e.g., "Order #2113567"

                // Use regex to extract just the number
                String orderNumber = orderText.replaceAll("[^\\d]", "");

                // Print or use the order number
                System.out.println("Order Number: " + orderNumber);


                List<WebElement> elements = driver.findElements(By.xpath("//td[@class='a-left name']//a"));

// Store texts into separate strings
                String firstproduct = elements.get(0).getText();
                String secondproduct = elements.get(1).getText();


                // Locate the shipping info section
                WebElement shippingInfo = driver.findElement(By.className("shipping-info"));

// List of class names to capture
                String[] fields = {"name", "email", "phone", "fax", "address1", "city-state-zip ", "country"};

// StringBuilder to store the result line by line
                StringBuilder result = new StringBuilder();

                for (String field : fields) {
                    // WebElement element = shippingInfo.findElement(By.className(field));
                    WebElement element = shippingInfo.findElement(By.cssSelector("." + field.trim().replace(" ", ".")));
                    String text = element.getText().trim();
                    result.append(text).append("\n"); // Add each field on a new line
                }

// Final string with each field on a separate line
                String capturedText = result.toString();
                System.out.println(capturedText);
// -----------------------------------------------------------------------------------------------------


                row = sheet.getRow(rowIndex);
//                            if (row == null) {
//                                row = sheet.createRow(rowIndex);  // Only create if it doesn't exist
//                            }

//
//                            row.createCell(5).setCellValue(email);     // Column F
//                            row.createCell(6).setCellValue(password);  // Column G

                Cell cellH = row.createCell(7);
                cellH.setCellValue(capturedText);

                CellStyle style = workbook.createCellStyle();
                style.setWrapText(true);
                cellH.setCellStyle(style);

                row.setHeightInPoints(150);
                sheet.setColumnWidth(7, 10000);  // Column H

                row.createCell(8).setCellValue(orderNumber);  // Column I

                row.createCell(9).setCellValue(firstproduct);//J
                row.createCell(10).setCellValue(secondproduct);//k

                String currentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                row.createCell(11).setCellValue(currentDate);

                String currentTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));


                row.createCell(12).setCellValue(currentTime);
//                            row.createCell(5).setCellValue(email);     // Column F
//                            row.createCell(6).setCellValue(password);


// ✅ Move to the next row after processing the current one
                rowIndex++;


            }
        }

        driver.quit();
        // workbook.close();
        file.close();

        // Save changes to Excel
        FileOutputStream outFile = new FileOutputStream("C:\\Users\\202356\\OneDrive - RCG Global Services, Inc\\Automation_UnifiedFramework\\src\\test\\resources\\POC_data_sheet_v1.1.xlsx");
        workbook.write(outFile);
        outFile.close();
        workbook.close();


    }
    }
*/

