package API_Framework.data;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReader {


    public static Workbook getWorkbook(String path) throws IOException {
        FileInputStream fis = new FileInputStream("C:\\Users\\202356\\OneDrive - RCG Global Services, Inc\\Automation_UnifiedFramework\\src\\test\\resources\\POC_data_sheet_v1.1.xlsx");
        return new XSSFWorkbook(fis);
    }

    public static Sheet getSheet(Workbook workbook, String sheetName) {
        return workbook.getSheet(sheetName);
    }
}




