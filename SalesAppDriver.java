/*
 * Class: CMSC203
 * Instructor: 
 * Description: Console driver that prompts for input and output files, processes
 *              ragged sales data via SalesFileIO and SalesDataUtility, and writes a summary.
 * Due: MM/DD/YYYY
 * Platform/compiler: JavaSE-17 / Eclipse
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: 
 */
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SalesAppDriver {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the input sales filename: ");
        String inputFile = keyboard.nextLine().trim();

        System.out.print("Enter the output summary filename: ");
        String outputFile = keyboard.nextLine().trim();

        try {
            double[][] salesData = SalesFileIO.readSalesData(inputFile);
            SalesFileIO.writeSummary(outputFile, salesData);

            System.out.printf("Total Sales: %.2f%n", SalesDataUtility.getTotal(salesData));
            System.out.printf("Average Sale: %.2f%n", SalesDataUtility.getAverage(salesData));
            System.out.printf("Highest Sale: %.2f%n", SalesDataUtility.getHighestInArray(salesData));
            System.out.printf("Lowest Sale: %.2f%n", SalesDataUtility.getLowestInArray(salesData));

            for (int r = 0; r < salesData.length; r++) {
                System.out.printf("Row %d Total: %.2f | High: %.2f | Low: %.2f%n",
                        r,
                        SalesDataUtility.getRowTotal(salesData, r),
                        SalesDataUtility.getHighestInRow(salesData, r),
                        SalesDataUtility.getLowestInRow(salesData, r));
            }

            int maxCols = 0;
            for (int r = 0; r < salesData.length; r++) {
                if (salesData[r] != null && salesData[r].length > maxCols) {
                    maxCols = salesData[r].length;
                }
            }

            for (int c = 0; c < maxCols; c++) {
                System.out.printf("Column %d Total: %.2f%n", c, SalesDataUtility.getColumnTotal(salesData, c));
            }

            System.out.println("Summary written to " + outputFile);
        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not access file -> " + e.getMessage());
        } finally {
            keyboard.close();
        }
    }
}