import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(new BufferedInputStream(
                Files.newInputStream(Path.of("visitfj.in"))))) {
            int size = input.nextInt();
            int crossingTime = input.nextInt();
            if (size < 3 || size > 100 || crossingTime < 0 || crossingTime > 1_000_000) {
                throw new IllegalArgumentException("Expected N in 3..100 and T in 0..1000000");
            }
            int[][] meals = new int[size][size];
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    int meal = input.nextInt();
                    if (meal < 1 || meal > 100_000) {
                        throw new IllegalArgumentException("Expected a meal cost in 1..100000");
                    }
                    meals[row][col] = meal;
                }
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            long time = minimumTime(meals, crossingTime);
            Files.writeString(Path.of("visitfj.out"), time + "\n");
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static long minimumTime(int[][] meals, int crossingTime) {
        throw new UnsupportedOperationException("TASK: minimumTime");
    }
}
