package com.testerstalk.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Processes update pipeline from CommonUtils method (converted from RunUpdate.ts)
 * Author: Testers Talk
 */
public class RunUpdate {

    private static final Logger logger = LogManager.getLogger(RunUpdate.class);

    public static void main(String[] args) {
        try {
            CommonUtils.updateTestCaseStatusInTestPlan();
            logger.info("updateTestCaseStatusInTestPlan completed successfully");
        } catch (Exception e) {
            logger.error("Error executing updateTestCaseStatusInTestPlan", e);
            System.exit(1);
        }
    }
}
