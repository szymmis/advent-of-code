import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static boolean doesSequenceFit(String barcode, String initialSequence) {
        String sequence = initialSequence;

        for (int i = 0; i < barcode.length(); i++) {
            if (barcode.charAt(i) != '?' && barcode.charAt(i) != sequence.charAt(i % sequence.length())) {
                if (sequence.charAt(i % sequence.length()) == '?') {
                    char[] chars = sequence.toCharArray();
                    chars[i % sequence.length()] = barcode.charAt(i);
                    sequence = new String(chars);
                    continue;
                }

                return false;
            }
        }

        return true;
    }

    public static String getShortestSequence(String barcode) {
        for (int length = 1; length <= barcode.length(); length++) {
            String sequence = barcode.substring(0, length);

            if (doesSequenceFit(barcode, sequence)) {
                return sequence;
            }
        }

        throw new Error("No shortest sequence found");
    }

    public static int partOne(ArrayList<String> input) {
        int sum = 0;

        for (String barcode : input) {
            sum += getShortestSequence(barcode).length();
        }

        return sum;
    }

    public static int partTwo(ArrayList<String> input) {
        return getShortestSequence(String.join("", input).trim()).length();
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
