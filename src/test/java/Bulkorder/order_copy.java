package Bulkorder;

import com.github.javafaker.Faker;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Random;

public class order_copy {





        public static void main(String[] args) throws IOException, InterruptedException {


                    String excelFilePath = "C:\\Users\\202356\\OneDrive - RCG Global Services, Inc\\Automation_UnifiedFramework\\src\\test\\resources\\Bulk_Data.xlsx";
                    String sheetName = "1st try";

                    FileInputStream file = new FileInputStream(excelFilePath);
                    Workbook workbook = new XSSFWorkbook(file);
                    Sheet sheet = workbook.getSheet(sheetName);

                    WebDriver driver = new ChromeDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

                    for (int i = 2; i <= 3; i++) {
                        Row row = sheet.getRow(i);

//                        String email = row.getCell(5).getStringCellValue();     // Column F
//                        String password = row.getCell(6).getStringCellValue();  // Column G

                        if (row.getCell(5) != null && row.getCell(6) != null) {
                            String email = row.getCell(5).getStringCellValue();
                            String password = row.getCell(6).getStringCellValue();
                            // proceed with login


                            driver.get("https://demowebshop.tricentis.com/login");
                            driver.manage().window().maximize();
                            Thread.sleep(2000);
                            driver.findElement(By.id("Email")).sendKeys(email);
                            driver.findElement(By.id("Password")).sendKeys(password);
                            driver.findElement(By.className("login-button")).click();
                           // driver.manage().deleteAllCookies();
                            Thread.sleep(2000);
                            System.out.println("Login attempted for: " + email);
                            for (int j = 0; j< 2; j++) {

                                wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//h2[@class='product-title']")));

                                List<WebElement> products = driver.findElements(By.xpath("//h2[@class='product-title']"));
                                // Pick a random product

                                Random rand = new Random();
                                int randomIndex = rand.nextInt(products.size());
                                WebElement randomProduct = products.get(randomIndex);
                                // Click the product
                                randomProduct.click();
                                WebElement productNameElement = driver.findElement(By.xpath("//div[@class='product-name']/h1[@itemprop='name']"));
                                String productText = productNameElement.getText();
                                System.out.println("Product Name: " + productText);

                                Thread.sleep(2000);


                                // Click "Add to cart" button
                                WebElement addToCartButton = driver.findElement(By.xpath("//input[@value='Add to cart'][1]"));
                                addToCartButton.click();

                                System.out.println("Added product to cart: " );
                                driver.navigate().back();
                            }
                            driver.findElement(By.xpath("//a[@class='ico-cart']")).click();
                            driver.findElement(By.id("checkout")).click();
                            driver.findElement(By.xpath("//a[contains(text(),'Click here for order details')]")).click();

                            // Locate the shipping info section
                            WebElement shippingInfo = driver.findElement(By.className("shipping-info"));

// List of class names to capture
                            String[] fields = {"name", "email", "phone", "fax", "address1"};

// StringBuilder to store the result line by line
                            StringBuilder result = new StringBuilder();

                            for (String field : fields) {
                                WebElement element = shippingInfo.findElement(By.className(field));
                                String text = element.getText().trim();
                                result.append(text).append("\n"); // Add each field on a new line
                            }

// Final string with each field on a separate line
                            String capturedText = result.toString();
                            System.out.println(capturedText);
// -----------------------------------------------------------------------------------------------------
                        }
                    }

                    driver.quit();
                    workbook.close();
                    file.close();
                }
}
// final page-product list-   //td[@class='a-left name']//a