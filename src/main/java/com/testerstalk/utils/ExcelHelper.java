package com.testerstalk.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Excel Helper utility class
 * Author: Testers Talk
 */
public class ExcelHelper {
    
    private static final Logger logger = LogManager.getLogger(ExcelHelper.class);

    /**
     * Read Excel file and return as List of Maps
     */
    public static List<Map<String, String>> readExcelFile(String filePath, String sheetName) {
        logger.info("Reading Excel file: " + filePath + ", Sheet: " + sheetName);
        List<Map<String, String>> records = new ArrayList<>();
        
        try (FileInputStream fis = new FileInputStream(new File(filePath));
             Workbook workbook = new XSSFWorkbook(fis)) {
            
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                logger.warn("Sheet not found: " + sheetName);
                return records;
            }

            // Get header row
            Row headerRow = sheet.getRow(0);
            List<String> headers = new ArrayList<>();
            for (int i = 0; i < headerRow.getLastCellNum(); i++) {
                Cell cell = headerRow.getCell(i);
                headers.add(getCellValue(cell));
            }

            // Read data rows
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    Map<String, String> recordMap = new HashMap<>();
                    for (int j = 0; j < headers.size(); j++) {
                        Cell cell = row.getCell(j);
                        recordMap.put(headers.get(j), getCellValue(cell));
                    }
                    records.add(recordMap);
                }
            }
            logger.info("Successfully read " + records.size() + " records from Excel file");
        } catch (IOException e) {
            logger.error("Failed to read Excel file: " + filePath, e);
            throw new RuntimeException(e);
        }
        
        return records;
    }

    /**
     * Get cell value as string
     */
    private static String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf(cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return "";
        }
    }

    /**
     * Get specific row from Excel
     */
    public static Map<String, String> getExcelRow(String filePath, String sheetName, int rowIndex) {
        logger.info("Getting row " + rowIndex + " from Excel file: " + filePath);
        List<Map<String, String>> records = readExcelFile(filePath, sheetName);
        if (rowIndex < records.size()) {
            return records.get(rowIndex);
        } else {
            throw new IndexOutOfBoundsException("Row index out of bounds: " + rowIndex);
        }
    }
}
