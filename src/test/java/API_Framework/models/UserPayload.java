package API_Framework.models;

import org.apache.poi.ss.usermodel.Row;
import org.json.JSONObject;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class UserPayload {


    public static JSONObject fromRow(Row row) {
        String timeString = LocalTime.now().format(DateTimeFormatter.ofPattern("mmss"));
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
        return payload;
    }
}


