package API_Framework.base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class BaseTest {


    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://rahulshettyacademy.com/api/ecom/auth/register";
    }

    @AfterClass
    public void tearDown() {
        System.out.println("Test execution completed.");
    }
}

