package com.example.communityissuereporting;

public class Report {

    // We do this to increment for report ID
    private static int counter = 100;

    // Report fields
    private int id;
    private String category;
    private String subCategory;
    private String description;
    private String severity;
    private String status;
    private String assignedDepartment;
    private String maintenanceStart;
    private String maintenanceEnd;
    private String imagePath;

    // Constructor for new report
    public Report(String category, String subCategory, String description, String severity) {
        this.id = counter++;
        this.category = category;
        this.subCategory = subCategory;
        this.description = description;
        this.severity = severity;
        this.status = "Pending";
    }

    // Constructor for loading from file
    public Report(int id, String category, String subCategory,
                  String description, String severity,
                  String status, String assignedDepartment,
                  String maintenanceStart, String maintenanceEnd,
                  String imagePath) {

        this.id = id;
        this.category = category;
        this.subCategory = subCategory;
        this.description = description;
        this.severity = severity;
        this.status = status;
        this.assignedDepartment = assignedDepartment;
        this.maintenanceStart = maintenanceStart;
        this.maintenanceEnd = maintenanceEnd;
        this.imagePath = imagePath;

        // Prevent duplicate ID
        if (id >= counter) {
            counter = id + 1;
        }
    }

    // Getters
    public int getId() { return id; }
    public String getCategory() { return category; }
    public String getSubCategory() { return subCategory; }
    public String getDescription() { return description; }
    public String getSeverity() { return severity; }
    public String getStatus() { return status; }
    public String getAssignedDepartment() { return assignedDepartment; }
    public String getMaintenanceStart() { return maintenanceStart; }
    public String getMaintenanceEnd() { return maintenanceEnd; }
    public String getImagePath() { return imagePath; }

    // Setters
    public void setStatus(String status) { this.status = status; }
    public void setAssignedDepartment(String assignedDepartment) { this.assignedDepartment = assignedDepartment; }
    public void setMaintenanceDates(String start, String end) {
        this.maintenanceStart = start;
        this.maintenanceEnd = end;
    }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    // Used when loading counter from file if needed
    public static void setCounter(int value) {
        counter = value;
    }
}