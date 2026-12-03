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
        return -1;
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
