/*
 * Class: CMSC203
 * Instructor: 
 * Description: Reads sales figures from a file into a ragged 2D array and writes a summary report.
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
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class SalesFileIO {

    public static double[][] readSalesData(String filename) throws FileNotFoundException {
        ArrayList<double[]> rowList = new ArrayList<>();
        Scanner fileScanner = new Scanner(new File(filename));

        while (fileScanner.hasNextLine()) {
            String currentLine = fileScanner.nextLine().trim();
            if (!currentLine.isEmpty()) {
                String[] parts = currentLine.split("\\s+");
                double[] deptSales = new double[parts.length];
                for (int idx = 0; idx < parts.length; idx++) {
                    deptSales[idx] = Double.parseDouble(parts[idx]);
                }
                rowList.add(deptSales);
            }
        }
        fileScanner.close();

        double[][] result = new double[rowList.size()][];
        for (int r = 0; r < rowList.size(); r++) {
            result[r] = rowList.get(r);
        }
        return result;
    }

    public static void writeSummary(String filename, double[][] data) throws FileNotFoundException {
        PrintWriter outFile = new PrintWriter(new File(filename));

        outFile.printf("Total Sales: %.2f%n", SalesDataUtility.getTotal(data));
        outFile.printf("Average Sale: %.2f%n", SalesDataUtility.getAverage(data));
        outFile.printf("Highest Sale: %.2f%n", SalesDataUtility.getHighestInArray(data));
        outFile.printf("Lowest Sale: %.2f%n", SalesDataUtility.getLowestInArray(data));

        if (data != null) {
            for (int r = 0; r < data.length; r++) {
                outFile.printf("Row %d Total: %.2f%n", r, SalesDataUtility.getRowTotal(data, r));
            }

            int widestRow = 0;
            for (int r = 0; r < data.length; r++) {
                if (data[r] != null && data[r].length > widestRow) {
                    widestRow = data[r].length;
                }
            }

            for (int c = 0; c < widestRow; c++) {
                outFile.printf("Column %d Total: %.2f%n", c, SalesDataUtility.getColumnTotal(data, c));
            }
        }

        outFile.close();
    }
}