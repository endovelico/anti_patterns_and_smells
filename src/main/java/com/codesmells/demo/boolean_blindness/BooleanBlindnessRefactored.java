package com.codesmells.demo.boolean_blindness;

import com.codesmells.demo.boolean_blindness.common.ReportType;

public class BooleanBlindnessRefactored {

    public void generateReport(ReportType reportType) {
        if (reportType == ReportType.DETAILED) {
            System.out.println("Generating detailed report...");
        } else {
            System.out.println("Generating summary report...");
        }
    }
}
