package com.codesmells.demo.required_setup_and_teardown;

import com.codesmells.demo.required_setup_and_teardown.common.DatabaseConnection;

public class RequiredSetupAndTeardown {

    private DatabaseConnection connection;

    public void setup(String url) {
        this.connection = new DatabaseConnection(url);
        this.connection.open();
    }

    public String generateReport(int id) {
        return "Report " + id + " using DB";
    }

    public void teardown() {
        connection.close();
    }
}
