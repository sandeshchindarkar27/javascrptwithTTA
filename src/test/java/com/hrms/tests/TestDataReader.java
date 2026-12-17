package com.hrms.tests;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public final class TestDataReader {
    private TestDataReader() {}

    public static String[] getRow(String scenario) {
        try (InputStream input = TestDataReader.class.getClassLoader()
                .getResourceAsStream("test-data.csv")) {
            if (input == null) throw new RuntimeException("test-data.csv not found");
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(input, StandardCharsets.UTF_8))) {
                reader.readLine();
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] values = line.split(",", -1);
                    if (values.length == 3 && values[0].equalsIgnoreCase(scenario)) {
                        return new String[] {values[1].trim(), values[2].trim()};
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Unable to read test data", e);
        }
        throw new RuntimeException("Test data scenario not found: " + scenario);
    }
}
