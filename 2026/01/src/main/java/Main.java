import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    static List<Integer> getCountedIds(List<String> input) {
        List<Integer> ids = input.stream().map(Integer::parseInt).collect(Collectors.toList());

        HashMap<Integer, Integer> counts = new HashMap<Integer, Integer>();

        for (int id : ids) {
            counts.put(id, counts.getOrDefault(id, 0) + 1);
        }

        return counts.entrySet().stream().sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .map(val -> val.getKey()).collect(Collectors.toList());
    }

    public static int partOne(ArrayList<String> input) {
        return getCountedIds(input).stream().limit(3).reduce(1,
                (total, val) -> total * val);
    }

    public static int partTwo(ArrayList<String> input) {
        List<Integer> countedIds = getCountedIds(input);
        return countedIds.stream().skip(countedIds.size() - 3).reduce(1,
                (total, val) -> total * val);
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
