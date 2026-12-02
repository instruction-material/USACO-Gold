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

    private record State(int row, int col, int phase, long time) {}

    static long minimumTime(int[][] meals, int crossingTime) {
        int size = meals.length;
        int[] rowStep = {-1, 0, 1, 0};
        int[] colStep = {0, 1, 0, -1};
        long[][][] best = new long[size][size][3];
        for (long[][] row : best) {
            for (long[] cell : row) {
                Arrays.fill(cell, Long.MAX_VALUE);
            }
        }
        best[0][0][0] = 0;
        PriorityQueue<State> queue = new PriorityQueue<>(Comparator.comparingLong(State::time));
        queue.add(new State(0, 0, 0, 0));

        while (!queue.isEmpty()) {
            State state = queue.remove();
            if (state.time != best[state.row][state.col][state.phase]) {
                continue;
            }
            if (state.row == size - 1 && state.col == size - 1) {
                return state.time;
            }
            int phase = (state.phase + 1) % 3;
            for (int dir = 0; dir < 4; dir++) {
                int row = state.row + rowStep[dir];
                int col = state.col + colStep[dir];
                if (row < 0 || row >= size || col < 0 || col >= size) {
                    continue;
                }
                long time = state.time + crossingTime;
                if (phase == 0) {
                    time += meals[row][col];
                }
                if (time < best[row][col][phase]) {
                    best[row][col][phase] = time;
                    queue.add(new State(row, col, phase, time));
                }
            }
        }
        throw new IllegalStateException("The grid always has a route");
    }
}
