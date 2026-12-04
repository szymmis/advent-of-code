import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static int partOne(ArrayList<String> input) {
        Grid grid = new Grid(input);

        int squaresCount = 0;

        for (int y = 0; y < grid.getHeight(); y++) {
            for (int x = 0; x < grid.getWidth(); x++) {
                for (int size = 1; size < Math.min(grid.getWidth() - x, grid.getHeight() - y); size++) {
                    if (grid.get(x, y) == '#' && grid.get(x + size, y) == '#' && grid.get(x, y + size) == '#'
                            && grid.get(x + size, y + size) == '#') {
                        squaresCount++;
                    }
                }
            }
        }

        return squaresCount;
    }

    public static int partTwo(ArrayList<String> input) {
        int squaresCount = 0;

        Grid grid = new Grid(input);

        ArrayList<Vector2> points = new ArrayList<>();

        for (int y = 0; y < grid.getHeight(); y++) {
            for (int x = 0; x < grid.getWidth(); x++) {
                if (grid.get(x, y) == '#') {
                    points.add(new Vector2(x, y));
                }
            }
        }

        ArrayList<Vector2[]> sides = new ArrayList<>();

        for (int i = 0; i < points.size(); i++) {
            for (int j = i + 1; j < points.size(); j++) {
                Vector2[] pair = { points.get(i), points.get(j) };
                sides.add(pair);
            }
        }

        for (Vector2[] side : sides) {
            Vector2 a = side[0];
            Vector2 b = side[1];

            int dx = b.getX() - a.getX();
            int dy = b.getY() - a.getY();

            if (grid.charAtEquals(a.add(dy, -dx), '#') && grid.charAtEquals(b.add(dy, -dx), '#')) {
                squaresCount++;
            }

            if (grid.charAtEquals(a.add(-dy, dx), '#') && grid.charAtEquals(b.add(-dy, dx), '#')) {
                squaresCount++;
            }
        }

        return squaresCount / 4;
    }

    public static void main() {
        File input = new File("input.txt");
        ArrayList<String> lines = new ArrayList<>();

        try (Scanner reader = new Scanner(input)) {
            while (reader.hasNextLine()) {
                lines.add(reader.nextLine());
            }

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        System.out.println("Part One: " + partOne(lines));
        System.out.println("Part Two: " + partTwo(lines));
    }
}
