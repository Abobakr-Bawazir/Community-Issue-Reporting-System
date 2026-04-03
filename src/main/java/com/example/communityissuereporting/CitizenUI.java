package com.example.communityissuereporting;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import java.util.List;

public class CitizenUI {

    private VBox layout;
    private String selectedImagePath = null; // store selected image path

    public CitizenUI(Stage primaryStage) {

        //   Citizen UI Address
        Label title = new Label("Citizen - Submit or Check Report");

        //    Category
        ComboBox<String> categoryBox = new ComboBox<>();
        categoryBox.setItems(FXCollections.observableArrayList(CategoryData.categories.keySet()));
        categoryBox.setPromptText("Select Category");

        //   Sub-Category
        ComboBox<String> subCategoryBox = new ComboBox<>();
        subCategoryBox.setPromptText("Select Sub-Category");
        categoryBox.setOnAction(e -> {
            String selected = categoryBox.getValue();
            List<String> subCats = CategoryData.categories.get(selected);
            subCategoryBox.setItems(FXCollections.observableArrayList(subCats));

        });

        //   Description
        TextArea descriptionArea = new TextArea();
        descriptionArea.setPromptText("Enter description of the issue");

        //   Severity
        ComboBox<String> severityBox = new ComboBox<>();
        severityBox.setPromptText("Severity");
        severityBox.setItems(FXCollections.observableArrayList("Low", "Medium", "High"));

        //    Image Upload
        Button uploadBtn = new Button("Attach Image (Optional)");
        uploadBtn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select an Image");
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
            );
            File file = fileChooser.showOpenDialog(primaryStage);
            if (file != null) {
                selectedImagePath = file.getAbsolutePath();
                showAlert("Image Selected", "Image attached: " + file.getName());
            }
        });

        //    Submit Report
        Button submitBtn = new Button("Submit Report");
        submitBtn.setOnAction(e -> {
            Report report = new Report(
                    categoryBox.getValue(),
                    subCategoryBox.getValue(),
                    descriptionArea.getText(),
                    severityBox.getValue()
            );
            report.setImagePath(selectedImagePath); // save image path if provided
            ReportManager.addReport(report);
            showAlert("Report Submitted", "Your Report ID is: " + report.getId());
        });

        //     Check Report Status
        TextField checkIdField = new TextField();
        checkIdField.setPromptText("Enter Report ID to check");

        Button checkBtn = new Button("Check Status");
        checkBtn.setOnAction(e -> {
            try {
                int id = Integer.parseInt(checkIdField.getText());
                Report r = ReportManager.getReportById(id);
                if (r != null) {
                    StringBuilder details = new StringBuilder();
                    details.append("Report ID: ").append(r.getId()).append("\n");
                    details.append("Category: ").append(r.getCategory()).append("\n");
                    details.append("Sub-category: ").append(r.getSubCategory()).append("\n");
                    details.append("Description: ").append(r.getDescription()).append("\n");
                    details.append("Severity: ").append(r.getSeverity()).append("\n");
                    details.append("Status: ").append(r.getStatus()).append("\n");
                    details.append("Assigned Department: ").append(r.getAssignedDepartment() != null ? r.getAssignedDepartment() : "Not assigned").append("\n");
                    details.append("Maintenance: ").append(r.getMaintenanceStart() != null ? r.getMaintenanceStart() : "-")
                            .append(" to ")
                            .append(r.getMaintenanceEnd() != null ? r.getMaintenanceEnd() : "-").append("\n");
                    details.append("Image: ").append(r.getImagePath() != null ? r.getImagePath() : "No image attached").append("\n");

                    showAlert("Report Details", details.toString());
                } else {
                    showAlert("Not Found", "No report found with ID: " + id);
                }
            } catch (NumberFormatException ex) {
                showAlert("Error", "Invalid ID format");
            }
        });

        //   Back Button
        Button backBtn = new Button("Back to Main Menu");
        backBtn.setOnAction(e -> {
            MainMenuUI menu = new MainMenuUI(primaryStage);
            Scene scene = new Scene(menu.getLayout(), 600, 500);
            primaryStage.setScene(scene);
        });

        //    Layout
        layout = new VBox(10, title, categoryBox, subCategoryBox, descriptionArea,
                severityBox, uploadBtn, submitBtn, new Separator(),
                new Label("Check Report Status:"), checkIdField, checkBtn, new Separator(), backBtn);
        layout.setStyle("-fx-padding: 15;");
    }

    public VBox getLayout() {
        return layout;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
