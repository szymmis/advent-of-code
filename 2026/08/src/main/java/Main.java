import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    static long getSequenceSum(long N) {
        return (long) ((2 + ((float) N - 1)) / 2.0 * (float) N);
    }

    static char getPasswordCharacter(long i, String seed) {
        if (i == 0) {
            throw new Error("i cannot be equal to 0");
        }

        if (i <= seed.length()) {
            return seed.charAt((int) i - 1);
        }

        long N = (long) Math.ceil((-1 + Math.sqrt(8 * (i - (long) seed.length()) + 1)) / 2.0);

        long previousSequenceSum = getSequenceSum(N - 1);
        long circledNumber = i - (seed.length() + previousSequenceSum);

        return getPasswordCharacter(N + N - circledNumber, seed);
    }

    public static String partOne(ArrayList<String> input) {
        String seed = input.get(0).substring("Seed: ".length());
        int start = Integer.parseInt(input.get(1).substring("Password start: ".length()));
        int length = Integer.parseInt(input.get(2).substring("Password length: ".length()));

        ArrayList<Character> characters = new ArrayList<>();

        for (int i = 0; i < length; i++) {
            characters.add(getPasswordCharacter(start + i, seed));
        }

        return characters.stream().map(String::valueOf).collect(Collectors.joining());
    }

    public static String partTwo(ArrayList<String> input) {
        String seed = input.get(0).substring("Seed: ".length());
        long start = Integer.parseInt(input.get(1).substring("Password start: ".length())) + 100000000000000l;
        int length = Integer.parseInt(input.get(2).substring("Password length: ".length()));

        ArrayList<Character> characters = new ArrayList<>();

        for (int i = 0; i < length; i++) {
            characters.add(getPasswordCharacter(start + i, seed));
        }

        return characters.stream().map(String::valueOf).collect(Collectors.joining());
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
