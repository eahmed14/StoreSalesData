/*
 * Class: CMSC203
 * Instructor: Dr.Tarek
 * Description: Utility class providing static methods for analyzing ragged 2D sales arrays.
 * Due: 12/01/2026
 * Platform/compiler: JavaSE-17 / Eclipse
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Ezedin Ahmed
 */
public class SalesDataUtility {

    /**
     * Returns the total of all values in the ragged 2D array.
     */
    public static double getTotal(double[][] data) {
        if (data == null) {
            return 0.0;
        }

        double total = 0.0;
        for (int row = 0; row < data.length; row++) {
            if (data[row] != null) {
                for (int col = 0; col < data[row].length; col++) {
                    total += data[row][col];
                }
            }
        }
        return total;
    }

    /**
     * Returns the average of all values in the ragged 2D array.
     */
    public static double getAverage(double[][] data) {
        if (data == null) {
            return 0.0;
        }

        double total = 0.0;
        int count = 0;
        for (int row = 0; row < data.length; row++) {
            if (data[row] != null) {
                for (int col = 0; col < data[row].length; col++) {
                    total += data[row][col];
                    count++;
                }
            }
        }
        return count == 0 ? 0.0 : total / count;
    }

    /**
     * Returns the total of all values in a single row.
     */
    public static double getRowTotal(double[][] data, int row) {
        if (data == null || row < 0 || row >= data.length || data[row] == null) {
            return 0.0;
        }

        double total = 0.0;
        for (int col = 0; col < data[row].length; col++) {
            total += data[row][col];
        }
        return total;
    }

    /**
     * Returns the total of all values in a given column across rows that have that index.
     */
    public static double getColumnTotal(double[][] data, int col) {
        if (data == null || col < 0) {
            return 0.0;
        }

        double total = 0.0;
        for (int row = 0; row < data.length; row++) {
            if (data[row] != null && col < data[row].length) {
                total += data[row][col];
            }
        }
        return total;
    }

    /**
     * Returns the highest value in a specified row.
     */
    public static double getHighestInRow(double[][] data, int row) {
        if (data == null || row < 0 || row >= data.length || data[row] == null || data[row].length == 0) {
            return 0.0;
        }

        double highest = data[row][0];
        for (int col = 1; col < data[row].length; col++) {
            if (data[row][col] > highest) {
                highest = data[row][col];
            }
        }
        return highest;
    }

    /**
     * Returns the lowest value in a specified row.
     */
    public static double getLowestInRow(double[][] data, int row) {
        if (data == null || row < 0 || row >= data.length || data[row] == null || data[row].length == 0) {
            return 0.0;
        }

        double lowest = data[row][0];
        for (int col = 1; col < data[row].length; col++) {
            if (data[row][col] < lowest) {
                lowest = data[row][col];
            }
        }
        return lowest;
    }

    /**
     * Returns the highest value across the entire ragged 2D array.
     */
    public static double getHighestInArray(double[][] data) {
        if (data == null) {
            return 0.0;
        }

        boolean initialized = false;
        double highest = 0.0;

        for (int row = 0; row < data.length; row++) {
            if (data[row] != null) {
                for (int col = 0; col < data[row].length; col++) {
                    if (!initialized || data[row][col] > highest) {
                        highest = data[row][col];
                        initialized = true;
                    }
                }
            }
        }
        return initialized ? highest : 0.0;
    }

    /**
     * Returns the lowest value across the entire ragged 2D array.
     */
    public static double getLowestInArray(double[][] data) {
        if (data == null) {
            return 0.0;
        }

        boolean initialized = false;
        double lowest = 0.0;

        for (int row = 0; row < data.length; row++) {
            if (data[row] != null) {
                for (int col = 0; col < data[row].length; col++) {
                    if (!initialized || data[row][col] < lowest) {
                        lowest = data[row][col];
                        initialized = true;
                    }
                }
            }
        }
        return initialized ? lowest : 0.0;
    }
}