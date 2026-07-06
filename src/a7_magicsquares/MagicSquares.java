import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/*
 * MIT 6.092 - Assignment 7: Magic Squares!
 *
 * Reads a magic square from a tab-separated text file and checks whether it is
 * magic: all rows, all columns, and both diagonals sum to the same constant.
 *
 * Reading (per the assignment hints):
 *   - Read the file line by line.
 *   - Split each line on the tab character with line.split("\t").
 *   - Convert each token with Integer.valueOf(token).
 *   - Handle / rethrow IOException.
 *
 * The required part only checks the rows; the optional part additionally checks
 * the columns and the two diagonals. Both are implemented here.
 *
 * The two provided files are genuine magic squares:
 *   Mercury.txt -> 8x8, magic constant 260
 *   Luna.txt    -> 9x9, magic constant 369
 *
 * Usage: java MagicSquares [file1.txt file2.txt ...]
 * If no arguments are given, it reads data/Mercury.txt and data/Luna.txt.
 */
public class MagicSquares {

    /** Reads a whitespace/tab-separated square of integers from a file. */
    public static int[][] readSquare(String filename) throws IOException {
        ArrayList<int[]> rows = new ArrayList<int[]>();
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        try {
            String line;
            while ((line = reader.readLine()) != null) {
                // Strip any trailing carriage returns / whitespace from the line.
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] tokens = line.split("\t");
                int[] row = new int[tokens.length];
                for (int i = 0; i < tokens.length; i++) {
                    row[i] = Integer.valueOf(tokens[i].trim());
                }
                rows.add(row);
            }
        } finally {
            reader.close();
        }
        return rows.toArray(new int[0][]);
    }

    /** Sum of a single row. */
    private static int rowSum(int[][] square, int r) {
        int sum = 0;
        for (int c = 0; c < square[r].length; c++) {
            sum += square[r][c];
        }
        return sum;
    }

    /** Sum of a single column. */
    private static int colSum(int[][] square, int c) {
        int sum = 0;
        for (int r = 0; r < square.length; r++) {
            sum += square[r][c];
        }
        return sum;
    }

    /**
     * Checks whether the square is magic. Reports the row sums (required part)
     * and the column and diagonal sums (optional part). Returns true if every
     * row, column and both diagonals share the same constant.
     */
    public static boolean isMagic(int[][] square, String name) {
        int n = square.length;
        boolean square_ok = true;

        // Basic sanity: must be square (n rows, each of length n).
        for (int r = 0; r < n; r++) {
            if (square[r].length != n) {
                System.out.println(name + ": not square (row " + r + " has "
                        + square[r].length + " entries, expected " + n + ").");
                return false;
            }
        }

        int constant = rowSum(square, 0);
        System.out.println(name + " (" + n + "x" + n
                + "), candidate magic constant = " + constant);

        // Required: check all rows.
        for (int r = 0; r < n; r++) {
            int s = rowSum(square, r);
            System.out.println("  row " + r + " sum = " + s
                    + (s == constant ? " (ok)" : " (MISMATCH)"));
            if (s != constant) {
                square_ok = false;
            }
        }

        // Optional: check all columns.
        for (int c = 0; c < n; c++) {
            int s = colSum(square, c);
            if (s != constant) {
                System.out.println("  col " + c + " sum = " + s + " (MISMATCH)");
                square_ok = false;
            }
        }

        // Optional: check both diagonals.
        int diag1 = 0;
        int diag2 = 0;
        for (int i = 0; i < n; i++) {
            diag1 += square[i][i];
            diag2 += square[i][n - 1 - i];
        }
        if (diag1 != constant) {
            System.out.println("  main diagonal sum = " + diag1 + " (MISMATCH)");
            square_ok = false;
        }
        if (diag2 != constant) {
            System.out.println("  anti-diagonal sum = " + diag2 + " (MISMATCH)");
            square_ok = false;
        }

        System.out.println(name + ": "
                + (square_ok
                        ? "IS a magic square (all rows, columns and both diagonals = "
                                + constant + ")."
                        : "is NOT a magic square."));
        return square_ok;
    }

    public static void main(String[] arguments) throws IOException {
        String[] files;
        if (arguments.length > 0) {
            files = arguments;
        } else {
            files = new String[] {"data/Mercury.txt", "data/Luna.txt"};
        }

        for (String file : files) {
            // Derive a friendly name from the filename.
            String name = file;
            int slash = Math.max(file.lastIndexOf('/'), file.lastIndexOf('\\'));
            if (slash >= 0) {
                name = file.substring(slash + 1);
            }

            int[][] square = readSquare(file);
            isMagic(square, name);
            System.out.println();
        }
    }
}
