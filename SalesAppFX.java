/*
 * Class: CMSC203
 * Instructor: 
 * Description: JavaFX application for viewing ragged sales data, computing
 *              summary statistics via SalesDataUtility, and exporting reports via SalesFileIO.
 * Due: MM/DD/YYYY
 * Platform/compiler: JavaSE-17 / Eclipse
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: 
 */
import java.io.File;
import java.io.FileNotFoundException;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class SalesAppFX extends Application {

    private double[][] currentSalesData;
    private TextField filePathField;
    private TextArea summaryArea;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Store Sales Data Processor");

        filePathField = new TextField("salesdata.txt");
        filePathField.setPrefColumnCount(28);

        Button browseButton = new Button("Browse");
        Button loadButton = new Button("Load & Analyze");
        Button saveButton = new Button("Save Summary");

        HBox topBar = new HBox(10, new Label("Sales File:"), filePathField, browseButton, loadButton, saveButton);
        topBar.setPadding(new Insets(12));

        summaryArea = new TextArea();
        summaryArea.setEditable(false);
        summaryArea.setPrefRowCount(18);
        summaryArea.setPrefColumnCount(55);

        GridPane centerPane = new GridPane();
        centerPane.setPadding(new Insets(12));
        centerPane.add(summaryArea, 0, 0);

        browseButton.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Select Sales Data File");
            File chosen = chooser.showOpenDialog(primaryStage);
            if (chosen != null) {
                filePathField.setText(chosen.getPath());
            }
        });

        loadButton.setOnAction(e -> loadAndDisplayData());
        saveButton.setOnAction(e -> saveSummaryReport(primaryStage));

        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setCenter(centerPane);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void loadAndDisplayData() {
        String filename = filePathField.getText().trim();
        if (filename.isEmpty()) {
            showAlert("Missing File", "Please enter or choose a sales data file.");
            return;
        }

        try {
            currentSalesData = SalesFileIO.readSalesData(filename);
            summaryArea.setText(buildSummaryText(currentSalesData));
        } catch (FileNotFoundException ex) {
            showAlert("File Not Found", "Could not open file: " + filename);
        } catch (NumberFormatException ex) {
            showAlert("Invalid Data", "File contains non-numeric sales values.");
        }
    }

    private String buildSummaryText(double[][] data) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Total Sales:   $%.2f%n", SalesDataUtility.getTotal(data)));
        sb.append(String.format("Average Sale:  $%.2f%n", SalesDataUtility.getAverage(data)));
        sb.append(String.format("Highest Sale:  $%.2f%n", SalesDataUtility.getHighestInArray(data)));
        sb.append(String.format("Lowest Sale:   $%.2f%n%n", SalesDataUtility.getLowestInArray(data)));

        if (data == null || data.length == 0) {
            sb.append("No sales rows loaded.%n");
            return sb.toString();
        }

        int maxCols = 0;
        for (int r = 0; r < data.length; r++) {
            double rowTotal = SalesDataUtility.getRowTotal(data, r);
            double rowHigh = SalesDataUtility.getHighestInRow(data, r);
            double rowLow = SalesDataUtility.getLowestInRow(data, r);
            sb.append(String.format("Row %d -> Total: $%.2f | High: $%.2f | Low: $%.2f%n",
                    r, rowTotal, rowHigh, rowLow));

            if (data[r] != null && data[r].length > maxCols) {
                maxCols = data[r].length;
            }
        }

        sb.append("%n".formatted());
        for (int c = 0; c < maxCols; c++) {
            sb.append(String.format("Column %d Total: $%.2f%n", c, SalesDataUtility.getColumnTotal(data, c)));
        }

        return sb.toString();
    }

    private void saveSummaryReport(Stage ownerStage) {
        if (currentSalesData == null) {
            showAlert("No Data Loaded", "Load a sales data file before saving a summary.");
            return;
        }

        FileChooser chooser = new FileChooser();
        chooser.setTitle("Save Sales Summary");
        chooser.setInitialFileName("sales_summary.txt");
        File target = chooser.showSaveDialog(ownerStage);

        if (target != null) {
            try {
                SalesFileIO.writeSummary(target.getPath(), currentSalesData);
                showAlert("Saved", "Summary written to " + target.getName());
            } catch (FileNotFoundException ex) {
                showAlert("Save Error", "Unable to write file: " + target.getPath());
            }
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}