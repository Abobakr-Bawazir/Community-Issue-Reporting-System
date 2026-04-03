package com.example.communityissuereporting;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Callback;
import javafx.scene.layout.StackPane;

import java.io.File;

public class AdminUI {

    private VBox layout;

    public AdminUI(Stage primaryStage) {
        Label title = new Label("Admin - Manage Reports");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // Table for reports
        TableView<Report> reportTable = new TableView<>();
        reportTable.setItems(FXCollections.observableArrayList(ReportManager.getAllReports()));

        TableColumn<Report, Number> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()));

        TableColumn<Report, String> catCol = new TableColumn<>("Category");
        catCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCategory()));

        TableColumn<Report, String> subCatCol = new TableColumn<>("Sub-Category");
        subCatCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getSubCategory()));

        TableColumn<Report, String> sevCol = new TableColumn<>("Severity");
        sevCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getSeverity()));

        TableColumn<Report, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getStatus()));

        reportTable.getColumns().addAll(idCol, catCol, subCatCol, sevCol, statusCol);
        reportTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // Row color based on status
        reportTable.setRowFactory(new Callback<>() {
            @Override
            public TableRow<Report> call(TableView<Report> tableView) {
                return new TableRow<>() {
                    @Override
                    protected void updateItem(Report report, boolean empty) {
                        super.updateItem(report, empty);
                        if (report == null || empty) {
                            setStyle("");
                        } else {
                            switch (report.getStatus()) {
                                case "Pending":
                                    setStyle("-fx-background-color: #fff3b0;"); // Yellow
                                    break;
                                case "In Progress":
                                    setStyle("-fx-background-color: #b0d6ff;"); // Blue
                                    break;
                                case "Resolved":
                                    setStyle("-fx-background-color: #b0ffb4;"); // Green
                                    break;
                                default:
                                    setStyle("");
                            }
                        }
                    }
                };
            }
        });

        // Report title (based on citizen's category/sub-category)
        Label reportTitle = new Label("Select a report to view details");
        reportTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // Details area
        TextArea detailsArea = new TextArea();
        detailsArea.setEditable(false);


        ImageView imageView = new ImageView(new Image("file:yourImage.png"));
        imageView.setFitWidth(70); // Thumbnail inside the program
        imageView.setPreserveRatio(true);

         // Image View
        imageView.setOnMouseClicked(event -> {
            // New full-size image
            ImageView fullImageView = new ImageView(imageView.getImage());
            fullImageView.setPreserveRatio(true);

            // Calculate window size based on image size
            double imgWidth = fullImageView.getImage().getWidth();
            double imgHeight = fullImageView.getImage().getHeight();

            // Set maximum restrictions (in case the image is very large)
            double maxWidth = 800;
            double maxHeight = 600;

            // If the image is larger than the borders, resize it.
            if (imgWidth > maxWidth) {
                fullImageView.setFitWidth(maxWidth);
            }
            if (imgHeight > maxHeight) {
                fullImageView.setFitHeight(maxHeight);
            }

            // Create a new window
            Stage stage = new Stage();
            StackPane pane = new StackPane(fullImageView);
            Scene scene = new Scene(pane);

            stage.setScene(scene);
            stage.setTitle("View Image");
            stage.show();
        });



        // Status selection
        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.setItems(FXCollections.observableArrayList("Pending", "In Progress", "Resolved"));

        // Assigned Department - Malaysian companies with type of service
        ComboBox<String> deptBox = new ComboBox<>();
        deptBox.setPromptText("Assigned Department");
        deptBox.setItems(FXCollections.observableArrayList(
                "Water - Air Selangor",
                "Water - Indah Water Konsortium",
                "Electricity - Tenaga Nasional Berhad (TNB)",
                "Telecommunication - Telekom Malaysia",
                "Municipal - Dewan Bandaraya Kuala Lumpur (DBKL)",
                "Highway Maintenance - PLUS Expressways",
                "Other - Other"
        ));

        // Maintenance dates with DatePicker
        DatePicker startDatePicker = new DatePicker();
        DatePicker endDatePicker = new DatePicker();

        // Save button
        Button saveBtn = new Button("Save Changes");
        saveBtn.setDisable(true);

        // Back button
        Button backBtn = new Button("Back to Main Menu");
        backBtn.setOnAction(e -> {
            MainMenuUI menu = new MainMenuUI(primaryStage);
            Scene scene = new Scene(menu.getLayout(), 400, 300);
            primaryStage.setScene(scene);
        });

        // When selecting a report
        reportTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, selectedReport) -> {
            if (selectedReport != null) {
                reportTitle.setText(selectedReport.getCategory() + " - " + selectedReport.getSubCategory());

                // Fill details
                StringBuilder details = new StringBuilder();
                details.append("Report ID: ").append(selectedReport.getId()).append("\n");
                details.append("Description: ").append(selectedReport.getDescription()).append("\n");
                details.append("Severity: ").append(selectedReport.getSeverity()).append("\n");
                details.append("Status: ").append(selectedReport.getStatus()).append("\n");
                details.append("Assigned Department: ").append(selectedReport.getAssignedDepartment() != null ? selectedReport.getAssignedDepartment() : "Not assigned").append("\n");
                details.append("Maintenance: ").append(selectedReport.getMaintenanceStart() != null ? selectedReport.getMaintenanceStart() : "-")
                        .append(" to ")
                        .append(selectedReport.getMaintenanceEnd() != null ? selectedReport.getMaintenanceEnd() : "-").append("\n");
                details.append("Image: ").append(selectedReport.getImagePath() != null ? selectedReport.getImagePath() : "No image attached").append("\n");

                detailsArea.setText(details.toString());

                // Show image if exists
                if (selectedReport.getImagePath() != null) {
                    File imgFile = new File(selectedReport.getImagePath());
                    if (imgFile.exists()) {
                        imageView.setImage(new Image(imgFile.toURI().toString()));
                    } else {
                        imageView.setImage(null);
                    }
                } else {
                    imageView.setImage(null);
                }

                // Fill editable fields
                statusBox.setValue(selectedReport.getStatus());
                deptBox.setValue(selectedReport.getAssignedDepartment() != null ? selectedReport.getAssignedDepartment() : null);

                saveBtn.setDisable(false);
            }
        });

        // Save changes
        saveBtn.setOnAction(e -> {
            Report selected = reportTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selected.setStatus(statusBox.getValue());
                selected.setAssignedDepartment(deptBox.getValue());
                String startDate = startDatePicker.getValue() != null ? startDatePicker.getValue().toString() : null;
                String endDate = endDatePicker.getValue() != null ? endDatePicker.getValue().toString() : null;
                selected.setMaintenanceDates(startDate, endDate);
                showAlert("Success", "Report updated successfully!");
                reportTable.refresh();
            }
        });

        // Layout arrangement
        VBox leftSide = new VBox(10, reportTable);
        VBox rightSide = new VBox(10, reportTitle, detailsArea, imageView);
        HBox topLayout = new HBox(10, leftSide, rightSide);
        topLayout.setPadding(new Insets(10));


        VBox editLayout = new VBox(10,
                new Label("Edit Report:"),
                new Label("Status:"), statusBox,
                new Label("Assigned Department:"), deptBox,
                new Label("Maintenance Start Date:"), startDatePicker,
                new Label("Maintenance End Date:"), endDatePicker,
                saveBtn, backBtn);
        editLayout.setPadding(new Insets(10));

        layout = new VBox(15, title, topLayout, editLayout);
        layout.setPadding(new Insets(15));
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
