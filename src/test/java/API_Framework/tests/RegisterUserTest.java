package API_Framework.tests;

import API_Framework.base.BaseTest;
import API_Framework.config.ConfigManager;
import API_Framework.data.ExcelReader;
import API_Framework.models.UserPayload;
import API_Framework.services.UserService;
import API_Framework.utils.ExcelWriter;
import io.restassured.response.Response;
import org.apache.poi.ss.usermodel.*;
import org.json.JSONObject;
import org.testng.annotations.Test;

import java.io.FileOutputStream;
import java.io.IOException;


public class RegisterUserTest extends BaseTest {

    @Test
    public void registerUsersFromExcel() throws IOException {
        Workbook workbook = ExcelReader.getWorkbook(ConfigManager.EXCEL_PATH);
        Sheet sheet = ExcelReader.getSheet(workbook, ConfigManager.SHEET_NAME);
        UserService userService = new UserService();

        for (int i = 2; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            if (row == null) continue;

            JSONObject payload = UserPayload.fromRow(row);
            //  System.out.println("Payload for Row"+i+payload);
            System.out.println("Payload for row " + i + ": " + payload.toString(2));
            Response response = null;
            String status = "Fail";
            String message = "";

            try {
                response = userService.registerUser(payload);
                JSONObject jsonResponse = new JSONObject(response.getBody().asString());
                status = response.getStatusCode() == 200 ? "Pass" : "Fail";
                message = jsonResponse.optString("message", jsonResponse.optString("error", ""));
            } catch (Exception e) {
                message = "Error: " + e.getMessage();
            }

            ExcelWriter.writeResult(row, workbook, status, response != null ? response.getStatusCode() : 0, message);
        }

        FileOutputStream fos = new FileOutputStream(ConfigManager.EXCEL_PATH);
        workbook.write(fos);
        fos.close();
        workbook.close();
    }
}

