import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Set;

class Main {
    private static String[] readGroup(Scanner input, int cows, int columns) {
        String[] rows = new String[cows];
        for (int i = 0; i < cows; i++) {
            String row = input.next();
            if (row.length() != columns || !row.matches("[ACGT]+")) {
                throw new IllegalArgumentException("Expected an ACGT string of length M");
            }
            rows[i] = row;
        }
        return rows;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(new BufferedInputStream(
                Files.newInputStream(Path.of("cownomics.in"))))) {
            int cows = input.nextInt();
            int columns = input.nextInt();
            if (cows < 1 || cows > 500 || columns < 3 || columns > 500) {
                throw new IllegalArgumentException("Expected 1..500 cows per group and 3..500 columns");
            }
            String[] spotted = readGroup(input, cows, columns);
            String[] plain = readGroup(input, cows, columns);
            Set<String> spottedRows = new HashSet<>(Arrays.asList(spotted));
            for (String row : plain) {
                if (spottedRows.contains(row)) {
                    throw new IllegalArgumentException("The groups share a full row");
                }
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            int answer = shortestWindow(spotted, plain, columns);
            Files.writeString(Path.of("cownomics.out"), answer + "\n");
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static int shortestWindow(String[] spotted, String[] plain, int columns) {
        int[] longestMatch = new int[columns];
        for (String left : spotted) {
            for (String right : plain) {
                int equalRun = 0;
                for (int column = columns - 1; column >= 0; column--) {
                    equalRun = left.charAt(column) == right.charAt(column) ? equalRun + 1 : 0;
                    longestMatch[column] = Math.max(longestMatch[column], equalRun);
                }
            }
        }

        int shortest = columns;
        for (int start = 0; start < columns; start++) {
            int candidate = longestMatch[start] + 1;
            if (candidate <= columns - start) {
                shortest = Math.min(shortest, candidate);
            }
        }
        return shortest;
    }
}
