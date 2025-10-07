package API_Framework;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONObject;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
public class Last_copy {


    public static class Register {
        public Sheet sheet;
        public Workbook workbook;
        public String timeString;
        public Last_copy.Register.UserService userService;
        public String excelPath = "C:\\Users\\202356\\OneDrive - RCG Global Services, Inc\\Automation_UnifiedFramework\\src\\test\\resources\\POC_data_sheet_v1.1.xlsx";

        @BeforeClass
        public void setup() throws IOException {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("mmss");
            timeString = LocalTime.now().format(formatter);

            FileInputStream fis = new FileInputStream(excelPath);
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet("Synthetic_data_Reguser");
            userService = new Last_copy.Register.UserService();

            RestAssured.baseURI = "https://rahulshettyacademy.com/api/ecom/auth/register";
        }

        @Test
        public void registerUsersFromExcel() {
            // Create styles for Pass and Fail
            CellStyle passStyle = workbook.createCellStyle();
            passStyle.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
            passStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            CellStyle failStyle = workbook.createCellStyle();
            failStyle.setFillForegroundColor(IndexedColors.RED.getIndex());
            failStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            for (int i = 2; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                JSONObject payload = new JSONObject();
                payload.put("firstName", row.getCell(5).getStringCellValue().trim());
                payload.put("lastName", row.getCell(6).getStringCellValue().trim());
                payload.put("userEmail", row.getCell(7).getStringCellValue().trim() + timeString + "@gmail.com");
                payload.put("userRole", row.getCell(8).getStringCellValue().trim());
                payload.put("occupation", row.getCell(9).getStringCellValue().trim());
                payload.put("gender", row.getCell(10).getStringCellValue().trim());
                payload.put("userMobile", String.valueOf((long) row.getCell(11).getNumericCellValue()));
                payload.put("userPassword", row.getCell(12).getStringCellValue().trim());
                payload.put("confirmPassword", row.getCell(13).getStringCellValue().trim());
                payload.put("required", row.getCell(14).getBooleanCellValue());

                String status;
                String message;
                JSONObject jsonResponse = null;
                Response response = null;


                try {
                    System.out.println("Payload for row " + i + ": " + payload.toString(2));
                    response = userService.registerUser(payload);
                    String responseBody = response.getBody().asString();
                    jsonResponse = new JSONObject(responseBody);

                    int statusCode = response.getStatusCode();
                    status = statusCode == 200 ? "Pass" : "Fail";

                    // Write whatever message is available
                    if (jsonResponse.has("message")) {
                        message = jsonResponse.optString("message");
                    } else if (jsonResponse.has("error")) {
                        message = jsonResponse.optString("error");
                    } else {
                        message = ""; // Leave blank if no known field is present
                    }

                } catch (Exception e) {
                    status = "Fail";
                    if (jsonResponse != null && jsonResponse.has("error")) {
                        message = jsonResponse.optString("error");

                    } else {
                        message = "Error: " + e.getMessage();
                    }
                }



                LocalDateTime now = LocalDateTime.now();
                row.createCell(15).setCellValue(now.toLocalDate().toString());
                row.createCell(16).setCellValue(now.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm:ss")));

                Cell statusCodeCell = row.createCell(17);
                statusCodeCell.setCellValue(status);
                statusCodeCell.setCellStyle("Pass".equalsIgnoreCase(status) ? passStyle : failStyle);

                row.createCell(18).setCellValue(response != null ? response.getStatusCode() : 0);
                row.createCell(19).setCellValue(message);
            }
        }

        @AfterClass
        public void tearDown() throws IOException {
            FileOutputStream fos = new FileOutputStream(excelPath);
            workbook.write(fos);
            fos.close();
            workbook.close();
            System.out.println("Execution results written to Excel.");
        }

        // Simple UserService class
        public static class UserService {
            public Response registerUser(JSONObject payload) {
                return RestAssured
                        .given()
                        .header("Content-Type", "application/json")
                        .body(payload.toString())
                        .post();
            }
        }
    }
}
