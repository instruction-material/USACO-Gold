import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

class Main {
    record Point(int x, int y) {
        long energyTo(Point next) {
            long dx = (long) x - next.x;
            long dy = (long) y - next.y;
            return dx * dx + dy * dy;
        }
    }

    private static Point[] readPoints(Scanner input, int count) {
        Point[] points = new Point[count];
        for (int i = 0; i < count; i++) {
            int x = input.nextInt();
            int y = input.nextInt();
            if (x < 0 || x > 1000 || y < 0 || y > 1000) {
                throw new IllegalArgumentException("Coordinate outside 0..1000");
            }
            points[i] = new Point(x, y);
        }
        return points;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(new BufferedInputStream(
                Files.newInputStream(Path.of("checklist.in"))))) {
            int h = input.nextInt();
            int g = input.nextInt();
            if (h < 2 || h > 1000 || g < 1 || g > 1000) {
                throw new IllegalArgumentException("Expected 2..1000 H and 1..1000 G");
            }
            Point[] holsteins = readPoints(input, h);
            Point[] guernseys = readPoints(input, g);
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            long answer = minimumEnergy(holsteins, guernseys);
            Files.writeString(Path.of("checklist.out"), answer + "\n");
        } catch (IOException | IllegalArgumentException | java.util.NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static long minimumEnergy(Point[] holsteins, Point[] guernseys) {
        throw new UnsupportedOperationException("TASK: minimumEnergy");
    }
}
