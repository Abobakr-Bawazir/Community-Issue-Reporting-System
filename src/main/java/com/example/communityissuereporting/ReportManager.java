package com.example.communityissuereporting;

import java.io.*;
import java.util.ArrayList;

public class ReportManager {

    private static ArrayList<Report> reports = new ArrayList<>();
    private static final String FILE_NAME = "reports.txt";

    // Load reports when class is first used
    static {
        loadFromFile();
    }

    // Add new report
    public static void addReport(Report r) {
        reports.add(r);
        saveToFile();
    }

    // Get all reports
    public static ArrayList<Report> getAllReports() {
        return reports;
    }

    // Search by ID
    public static Report getReportById(int id) {
        for (Report r : reports) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    // Save reports to file
    private static void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Report r : reports) {
                writer.println(
                        r.getId() + "," +
                                r.getCategory() + "," +
                                r.getSubCategory() + "," +
                                r.getDescription() + "," +
                                r.getSeverity() + "," +
                                r.getStatus() + "," +
                                r.getAssignedDepartment() + "," +
                                r.getMaintenanceStart() + "," +
                                r.getMaintenanceEnd() + "," +
                                r.getImagePath()
                );
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load reports from file
    private static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                int id = Integer.parseInt(data[0]);
                String category = data[1];
                String subCategory = data[2];
                String description = data[3];
                String severity = data[4];
                String status = data[5];
                String assignedDepartment = data[6];
                String maintenanceStart = data[7];
                String maintenanceEnd = data[8];
                String imagePath = data[9];

                Report report = new Report(
                        id, category, subCategory,
                        description, severity,
                        status, assignedDepartment,
                        maintenanceStart, maintenanceEnd,
                        imagePath
                );

                reports.add(report);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}