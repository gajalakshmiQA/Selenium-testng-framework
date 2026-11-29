package com.qa.framework.utils;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtils {

    /** Reads a sheet into Object[][] for a TestNG DataProvider. Row 1 is treated as the header. */
    public static Object[][] readSheet(String filePath, String sheetName) {
        DataFormatter formatter = new DataFormatter();
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetName);
            }
            int rows = sheet.getLastRowNum();
            int cols = sheet.getRow(0).getLastCellNum();
            Object[][] data = new Object[rows][cols];

            for (int r = 1; r <= rows; r++) {
                Row row = sheet.getRow(r);
                for (int c = 0; c < cols; c++) {
                    Cell cell = (row == null) ? null : row.getCell(c);
                    data[r - 1][c] = (cell == null) ? "" : formatter.formatCellValue(cell).trim();
                }
            }
            return data;
        } catch (IOException e) {
            throw new RuntimeException("Could not read Excel file: " + filePath, e);
        }
    }
}
