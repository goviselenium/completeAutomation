package com.testerstalk.utils;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * CSV Helper utility class
 * Author: Testers Talk
 */
public class CsvHelper {
    
    private static final Logger logger = LogManager.getLogger(CsvHelper.class);

    /**
     * Read CSV file and return as List of Maps
     */
    public static List<Map<String, String>> readCsvFile(String filePath) {
        logger.info("Reading CSV file: " + filePath);
        List<Map<String, String>> records = new ArrayList<>();
        
        try (FileReader in = new FileReader(new File(filePath));
             CSVParser parser = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(in)) {
            
            for (CSVRecord record : parser) {
                Map<String, String> recordMap = record.toMap();
                records.add(recordMap);
            }
            logger.info("Successfully read " + records.size() + " records from CSV file");
        } catch (IOException e) {
            logger.error("Failed to read CSV file: " + filePath, e);
            throw new RuntimeException(e);
        }
        
        return records;
    }

    /**
     * Get specific row from CSV
     */
    public static Map<String, String> getCsvRow(String filePath, int rowIndex) {
        logger.info("Getting row " + rowIndex + " from CSV file: " + filePath);
        List<Map<String, String>> records = readCsvFile(filePath);
        if (rowIndex < records.size()) {
            return records.get(rowIndex);
        } else {
            throw new IndexOutOfBoundsException("Row index out of bounds: " + rowIndex);
        }
    }
}
