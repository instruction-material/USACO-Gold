import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Scanner;

class Main {
    private static int[] readOrder(Scanner input, int size) {
        int[] order = new int[size];
        boolean[] seen = new boolean[size + 1];
        for (int i = 0; i < size; i++) {
            int breed = input.nextInt();
            if (breed < 1 || breed > size || seen[breed]) {
                throw new IllegalArgumentException("Expected each breed once in each order");
            }
            seen[breed] = true;
            order[i] = breed;
        }
        return order;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(new BufferedInputStream(
                Files.newInputStream(Path.of("nocross.in"))))) {
            int size = input.nextInt();
            if (size < 1 || size > 1000) {
                throw new IllegalArgumentException("Expected N in 1..1000");
            }
            int[] left = readOrder(input, size);
            int[] right = readOrder(input, size);
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            int answer = maximumCrosswalks(left, right);
            Files.writeString(Path.of("nocross.out"), answer + "\n");
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static int maximumCrosswalks(int[] left, int[] right) {
        int[] best = new int[right.length + 1];
        for (int breed : left) {
            int diagonal = 0;
            for (int j = 1; j <= right.length; j++) {
                int above = best[j];
                int score = Math.max(above, best[j - 1]);
                if (Math.abs(breed - right[j - 1]) <= 4) {
                    score = Math.max(score, diagonal + 1);
                }
                best[j] = score;
                diagonal = above;
            }
        }
        return best[right.length];
    }
}
