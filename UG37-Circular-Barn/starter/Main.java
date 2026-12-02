import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(new BufferedInputStream(
                Files.newInputStream(Path.of("cbarn.in"))))) {
            int rooms = input.nextInt();
            if (rooms < 3 || rooms > 100_000) {
                throw new IllegalArgumentException("Expected 3..100000 rooms");
            }
            int[] arrivals = new int[rooms];
            long total = 0;
            for (int i = 0; i < rooms; i++) {
                arrivals[i] = input.nextInt();
                if (arrivals[i] < 0 || arrivals[i] > rooms) {
                    throw new IllegalArgumentException("Invalid cow count");
                }
                total += arrivals[i];
            }
            if (total != rooms || input.hasNext()) {
                throw new IllegalArgumentException("Expected one cow per room in total and no trailing input");
            }
            long answer = minimumEnergy(arrivals);
            Files.writeString(Path.of("cbarn.out"), answer + "\n");
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static long minimumEnergy(int[] arrivals) {
        throw new UnsupportedOperationException("TASK: minimumEnergy");
    }
}
