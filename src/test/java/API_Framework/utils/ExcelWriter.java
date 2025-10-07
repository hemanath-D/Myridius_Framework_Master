package API_Framework.utils;

import org.apache.poi.ss.usermodel.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExcelWriter {


    public static void writeResult(Row row, Workbook workbook, String status, int statusCode, String message) {
        CellStyle passStyle = workbook.createCellStyle();
        passStyle.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
        passStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        CellStyle failStyle = workbook.createCellStyle();
        failStyle.setFillForegroundColor(IndexedColors.RED.getIndex());
        failStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        LocalDateTime now = LocalDateTime.now();
        row.createCell(15).setCellValue(now.toLocalDate().toString());
        row.createCell(16).setCellValue(now.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm:ss")));

        Cell statusCell = row.createCell(17);
        statusCell.setCellValue(status);
        statusCell.setCellStyle("Pass".equalsIgnoreCase(status) ? passStyle : failStyle);

        row.createCell(18).setCellValue(statusCode);
        row.createCell(19).setCellValue(message);
    }
}

