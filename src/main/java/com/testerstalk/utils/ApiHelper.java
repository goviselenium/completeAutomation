package com.testerstalk.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * API Helper utility class for REST API testing
 * Author: Testers Talk
 */
public class ApiHelper {
    
    private static final Logger logger = LogManager.getLogger(ApiHelper.class);

    /**
     * GET request
     */
    public static Response getRequest(String endpoint, String baseUrl) {
        logger.info("Making GET request to: " + baseUrl + endpoint);
        try {
            return RestAssured
                    .given()
                    .baseUri(baseUrl)
                    .when()
                    .get(endpoint);
        } catch (Exception e) {
            logger.error("GET request failed: " + endpoint, e);
            throw e;
        }
    }

    /**
     * POST request
     */
    public static Response postRequest(String endpoint, String baseUrl, Object requestBody) {
        logger.info("Making POST request to: " + baseUrl + endpoint);
        try {
            return RestAssured
                    .given()
                    .baseUri(baseUrl)
                    .contentType("application/json")
                    .body(requestBody)
                    .when()
                    .post(endpoint);
        } catch (Exception e) {
            logger.error("POST request failed: " + endpoint, e);
            throw e;
        }
    }

    /**
     * PUT request
     */
    public static Response putRequest(String endpoint, String baseUrl, Object requestBody) {
        logger.info("Making PUT request to: " + baseUrl + endpoint);
        try {
            return RestAssured
                    .given()
                    .baseUri(baseUrl)
                    .contentType("application/json")
                    .body(requestBody)
                    .when()
                    .put(endpoint);
        } catch (Exception e) {
            logger.error("PUT request failed: " + endpoint, e);
            throw e;
        }
    }

    /**
     * PATCH request
     */
    public static Response patchRequest(String endpoint, String baseUrl, Object requestBody) {
        logger.info("Making PATCH request to: " + baseUrl + endpoint);
        try {
            return RestAssured
                    .given()
                    .baseUri(baseUrl)
                    .contentType("application/json")
                    .body(requestBody)
                    .when()
                    .patch(endpoint);
        } catch (Exception e) {
            logger.error("PATCH request failed: " + endpoint, e);
            throw e;
        }
    }

    /**
     * DELETE request
     */
    public static Response deleteRequest(String endpoint, String baseUrl) {
        logger.info("Making DELETE request to: " + baseUrl + endpoint);
        try {
            return RestAssured
                    .given()
                    .baseUri(baseUrl)
                    .when()
                    .delete(endpoint);
        } catch (Exception e) {
            logger.error("DELETE request failed: " + endpoint, e);
            throw e;
        }
    }
}
