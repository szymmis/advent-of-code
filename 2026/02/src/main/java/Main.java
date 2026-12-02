import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    static String sequence = "roygbv";

    public static int partOne(ArrayList<String> input) {
        char[] instructions = input.get(0).toCharArray();
        int position = 0;
        int moves = 0;

        for (char instruction : instructions) {
            int index = sequence.indexOf(instruction);

            if (position < index) {
                moves += index - position;
                position = index;
            } else {
                moves += sequence.length() - (position - index);
                position = index;
            }
        }

        return moves;
    }

    public static int partTwo(ArrayList<String> input) {
        char[] instructions = input.get(0).toCharArray();

        HashMap<Character, Integer> counts = new HashMap<>();

        for (char instruction : instructions) {
            counts.put(instruction, counts.getOrDefault(instruction, 0) + 1);
        }

        int position = 0;
        int moves = 0;

        outer: while (true) {
            moves += counts.getOrDefault(sequence.charAt(position), 0) * sequence.length();
            counts.put(sequence.charAt(position), 0);

            for (int offset = 1; offset < sequence.length(); offset++) {
                int nextMoveLength = sequence.length() - offset;
                int nextPosition = (position + nextMoveLength) % sequence.length();
                char nextWaypoint = sequence.charAt(nextPosition);

                if (counts.getOrDefault(nextWaypoint, 0) > 0) {
                    moves += nextMoveLength;
                    counts.put(nextWaypoint, counts.get(nextWaypoint) - 1);
                    position = nextPosition;
                    break;
                } else if (offset == sequence.length() - 1) {
                    break outer;
                }
            }
        }

        return moves;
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
