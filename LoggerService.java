package com.scd.refactored;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LoggerService {
    private List<String> logs = new ArrayList<>();

    public void log(String message) {
        logs.add(message);
    }

    public void exportLogs() {
        try {
            FileWriter fw = new FileWriter("logs.txt");
            for (String log : logs) {
                fw.write(log + "\n");
            }
            fw.close();
            System.out.println("Logs exported successfully.");
        } catch (IOException ex) {
            System.out.println("Log export error: " + ex.getMessage());
        }
    }
}