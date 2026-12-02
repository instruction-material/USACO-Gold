import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.Arrays;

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
        int h = holsteins.length;
        int g = guernseys.length;
        long unreachable = Long.MAX_VALUE / 2;
        long[][] lastH = new long[h + 1][g + 1];
        long[][] lastG = new long[h + 1][g + 1];
        for (int i = 0; i <= h; i++) {
            Arrays.fill(lastH[i], unreachable);
            Arrays.fill(lastG[i], unreachable);
        }
        lastH[1][0] = 0;
        for (int i = 1; i <= h; i++) {
            for (int j = 0; j <= g; j++) {
                Point currentH = holsteins[i - 1];
                if (i > 1) {
                    lastH[i][j] = lastH[i - 1][j] + holsteins[i - 2].energyTo(currentH);
                    if (j > 0) {
                        long viaG = lastG[i - 1][j] + guernseys[j - 1].energyTo(currentH);
                        lastH[i][j] = Math.min(lastH[i][j], viaG);
                    }
                }
                if (j > 0) {
                    Point currentG = guernseys[j - 1];
                    lastG[i][j] = lastH[i][j - 1] + currentH.energyTo(currentG);
                    if (j > 1) {
                        long viaG = lastG[i][j - 1] + guernseys[j - 2].energyTo(currentG);
                        lastG[i][j] = Math.min(lastG[i][j], viaG);
                    }
                }
            }
        }
        return lastH[h][g];
    }
}
