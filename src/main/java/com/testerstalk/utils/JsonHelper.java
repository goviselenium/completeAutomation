package com.testerstalk.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * JSON Helper utility class
 * Author: Testers Talk
 */
public class JsonHelper {
    
    private static final Logger logger = LogManager.getLogger(JsonHelper.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Load JSON file and return as Map
     */
    public static Map<String, Object> loadJsonAsMap(String filePath) {
        logger.info("Loading JSON file: " + filePath);
        try {
            File jsonFile = new File(filePath);
            return objectMapper.readValue(jsonFile, Map.class);
        } catch (IOException e) {
            logger.error("Failed to load JSON file: " + filePath, e);
            throw new RuntimeException(e);
        }
    }

    /**
     * Load JSON file and map to object
     */
    public static <T> T loadJsonAsObject(String filePath, Class<T> valueType) {
        logger.info("Loading JSON file: " + filePath + " as " + valueType.getSimpleName());
        try {
            File jsonFile = new File(filePath);
            return objectMapper.readValue(jsonFile, valueType);
        } catch (IOException e) {
            logger.error("Failed to load JSON file: " + filePath, e);
            throw new RuntimeException(e);
        }
    }

    /**
     * Write object to JSON file
     */
    public static void writeObjectToJson(String filePath, Object object) {
        logger.info("Writing object to JSON file: " + filePath);
        try {
            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(filePath), object);
            logger.info("Successfully wrote object to JSON file: " + filePath);
        } catch (IOException e) {
            logger.error("Failed to write object to JSON file: " + filePath, e);
            throw new RuntimeException(e);
        }
    }

    /**
     * Convert object to JSON string
     */
    public static String convertObjectToJsonString(Object object) {
        try {
            return objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValueAsString(object);
        } catch (IOException e) {
            logger.error("Failed to convert object to JSON string", e);
            throw new RuntimeException(e);
        }
    }
}
