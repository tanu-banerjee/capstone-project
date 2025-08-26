package com.wipro.automation.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ExcelUtil {
    
    public static void writeToExcel(String filePath, Map<String, List<String[]>> data) {
        try (Workbook workbook = new XSSFWorkbook()) {
            // Create sheets and write data
            data.forEach((sheetName, rows) -> {
                Sheet sheet = workbook.createSheet(sheetName);
                int rowNum = 0;
                
                // Create header row
                Row headerRow = sheet.createRow(rowNum++);
                headerRow.createCell(0).setCellValue("City Code");
                headerRow.createCell(1).setCellValue("City Name");
                headerRow.createCell(2).setCellValue("Airport Name");
                
                // Create data rows
                for (String[] rowData : rows) {
                    Row row = sheet.createRow(rowNum++);
                    for (int i = 0; i < rowData.length; i++) {
                        row.createCell(i).setCellValue(rowData[i]);
                    }
                }
                
                // Autosize columns
                for (int i = 0; i < 3; i++) {
                    sheet.autoSizeColumn(i);
                }
            });
            
            // Write to file
            try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
                workbook.write(fileOut);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
