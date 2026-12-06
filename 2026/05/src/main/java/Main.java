
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class Main {

    public static int partOne(ArrayList<String> input) {
        ArrayList<Button> buttons = new ArrayList<>();
        ArrayList<Button[]> combinations = new ArrayList<>();

        for (String s : input.get(0).split(" ")) {
            Button button = Button.parse(s);
            buttons.add(button);
            combinations.add(new Button[]{button});
        }

        for (int i = 0; i < combinations.size(); i++) {
            Button[] combination = combinations.get(i);

            if (combination.length < 3) {
                for (Button button : buttons) {
                    ArrayList<Button> c = new ArrayList<>(Arrays.asList(combination));
                    c.add(button);
                    combinations.add(c.toArray(Button[]::new));
                }
            }
        }

        HashSet<Integer> outcomes = new HashSet<>();

        for (Button[] combination : combinations) {
            int value = 0;
            for (Button button : combination) {
                value = button.call(value);
            }
            outcomes.add(value);
        }

        return outcomes.stream().mapToInt(Integer::intValue).sum();
    }

    public static int partTwo(ArrayList<String> input) {
        ArrayList<Button> buttons = new ArrayList<>();

        for (String s : input.get(0).split(" ")) {
            Button button = Button.parse(s);
            buttons.add(button);
        }

        HashSet<Integer> visited = new HashSet<>();
        ArrayList<Integer> numbersToVisit = new ArrayList<>();
        numbersToVisit.add(0);

        while (!numbersToVisit.isEmpty()) {
            int number = numbersToVisit.removeFirst();
            visited.add(number);

            for (Button button : buttons) {
                int value = button.call(number);
                if (!visited.contains(value) && !numbersToVisit.contains(value)) {
                    numbersToVisit.add(value);
                }
            }
        }

        return visited.stream().mapToInt(Integer::intValue).sum();
    }

    public static void main(String[] args) {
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
