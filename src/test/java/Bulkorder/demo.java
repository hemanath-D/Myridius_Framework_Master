/*package Bulkorder;

public class demo {
    package Bulkordering.tests;

import Bulkordering.base.BaseTest;
import Bulkordering.pages.LoginPage;
import Bulkordering.pages.OrderConfirmationPage;
import Bulkordering.utils.ExcelUtils;
import org.testng.annotations.Test;
import Bulk_TestData_UI.Pages.*;
import Bulk_TestData_UI.Utility.Excel_Utils;


import java.io.IOException;
import java.util.List;
import java.util.Map;

import Bulkordering.pages.ProductPage;

    public class OrderTest extends BaseTest {
        @Test
        public void placeOrders() throws IOException {
            ExcelUtils excel = new ExcelUtils("path/to/excel/file.xlsx");

            for (int i = 1; i <= 6; i++) {
                String username = excel.getCellData(i, 0);
                String password = excel.getCellData(i, 1);

                driver.get("https://yourwebsite.com/login");
                new LoginPage(driver).login(username, password);

                ProductPage productPage = new ProductPage(driver);
                int productCount = (i <= 2) ? 1 : (i <= 4) ? 2 : 3;

                for (int j = 0; j < productCount; j++) {
                    String productName = getProductName(j + (i - 1) * productCount); // Custom logic
                    productPage.addProductToCart(productName);
                    excel.setCellData(i, 2 + j, productName);
                }

                productPage.goToCartAndCheckout();

                OrderConfirmationPage confirmation = new OrderConfirmationPage(driver);
                excel.setCellData(i, 5, confirmation.getOrderDateTime().split(" ")[1]); // Time
                excel.setCellData(i, 6, confirmation.getOrderDateTime().split(" ")[0]); // Date
            }
        }

        private String getProductName(int index) {
            String[] products = {
                    "$25 Virtual Gift Card", "14.1-inch Laptop", "Build your own cheap computer",
                    "Build your own computer", "Build your own expensive computer", "Simple Computer"
            };
            return products[index % products.length];
        }
    }


}
*/