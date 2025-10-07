package Bulkorder;
import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Reguser {




        public static void main(String[] args) {
            // Set path to your ChromeDriver
           // System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

            WebDriver driver = new ChromeDriver();
            Faker faker = new Faker();

            String url = "https://demowebshop.tricentis.com/register"; // Replace with actual URL

            for (int i = 0; i < 25; i++) {
                driver.get(url);

                // Select gender (assuming Male radio button has id 'gender-male')
                WebElement genderMale = driver.findElement(By.id("gender-male"));
                genderMale.click();

                // Fill in personal details
                driver.findElement(By.id("FirstName")).sendKeys(faker.name().firstName());
                driver.findElement(By.id("LastName")).sendKeys(faker.name().lastName());
                String mail=faker.internet().emailAddress();
                driver.findElement(By.id("Email")).sendKeys(mail);
                System.out.println(mail);

                // Fill in password
                String password = faker.internet().password(8, 12);
                driver.findElement(By.id("Password")).sendKeys(password);
                System.out.println(password);;
                driver.findElement(By.id("ConfirmPassword")).sendKeys(password);

                // Click Register button
                driver.findElement(By.id("register-button")).click();

                // Optional: wait or validate registration before next iteration
                try {
                    Thread.sleep(2000); // Wait 2 seconds
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            driver.quit();
        }
    }




