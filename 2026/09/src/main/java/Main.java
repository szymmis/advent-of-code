import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static boolean canPieceConnectInDirection(Grid grid, Vector2 pos, Vector2 direction) {
        char c = grid.getOrDefault(pos.add(direction), '#');

        if (c == '.') {
            return true;
        }

        if (direction.equals(Vector2.LEFT)) {
            return c == '-' || c == 'L' || c == 'F';
        } else if (direction.equals(Vector2.UP)) {
            return c == '|' || c == 'F' || c == '7';
        } else if (direction.equals(Vector2.RIGHT)) {
            return c == '-' || c == 'J' || c == '7';
        } else if (direction.equals(Vector2.DOWN)) {
            return c == '|' || c == 'J' || c == 'L';
        }

        return false;
    }

    static char getValidPiece(Grid grid, int x, int y) {
        Vector2 pos = new Vector2(x, y);
        ArrayList<Character> validPieces = new ArrayList<>();

        if (canPieceConnectInDirection(grid, pos, Vector2.LEFT)) {
            if (canPieceConnectInDirection(grid, pos, Vector2.UP)) {
                if (grid.get(pos.add(Vector2.LEFT)) != '.' && grid.get(pos.add(Vector2.UP)) != '.') {
                    return 'J';
                } else {
                    validPieces.add('J');
                }
            }
            if (canPieceConnectInDirection(grid, pos, Vector2.RIGHT)) {
                if (grid.get(pos.add(Vector2.LEFT)) != '.' && grid.get(pos.add(Vector2.RIGHT)) != '.') {
                    return '-';
                } else {
                    validPieces.add('-');
                }
            }
            if (canPieceConnectInDirection(grid, pos, Vector2.DOWN)) {
                if (grid.get(pos.add(Vector2.LEFT)) != '.' && grid.get(pos.add(Vector2.DOWN)) != '.') {
                    return '7';
                } else {
                    validPieces.add('7');
                }

            }
        }

        if (canPieceConnectInDirection(grid, pos, Vector2.UP)) {
            if (canPieceConnectInDirection(grid, pos, Vector2.RIGHT)) {
                if (grid.get(pos.add(Vector2.UP)) != '.' && grid.get(pos.add(Vector2.RIGHT)) != '.') {
                    return 'L';
                } else {
                    validPieces.add('L');
                }
            }
            if (canPieceConnectInDirection(grid, pos, Vector2.DOWN)) {
                if (grid.get(pos.add(Vector2.UP)) != '.' && grid.get(pos.add(Vector2.DOWN)) != '.') {
                    return '|';
                } else {
                    validPieces.add('|');
                }
            }
        }

        if (canPieceConnectInDirection(grid, pos, Vector2.RIGHT)) {
            if (canPieceConnectInDirection(grid, pos, Vector2.DOWN)) {
                if (grid.get(pos.add(Vector2.RIGHT)) != '.' && grid.get(pos.add(Vector2.DOWN)) != '.') {
                    return 'F';
                } else {
                    validPieces.add('F');
                }
            }
        }

        if (validPieces.size() != 1) {
            return grid.get(x, y);
        }

        return validPieces.get(0);
    }

    static int getPieceCost(char piece) {
        switch (piece) {
            case '|':
                return 2;
            case '-':
                return 3;
            case 'F':
                return 5;
            case '7':
                return 7;
            case 'L':
                return 11;
            case 'J':
                return 13;
            default:
                return 0;
        }
    }

    public static long partOne(ArrayList<String> input) {
        Grid grid = new Grid(input);

        boolean shouldContinue = true;
        while (shouldContinue) {
            shouldContinue = false;

            for (int y = 0; y < grid.getHeight(); y++) {
                for (int x = 0; x < grid.getWidth(); x++) {
                    if (grid.get(x, y) == '.') {
                        char validPiece = getValidPiece(grid, x, y);
                        if (grid.get(x, y) != validPiece) {
                            grid.set(x, y, validPiece);
                            shouldContinue = true;
                        }
                    }
                }
            }
        }

        long cost = 0;

        for (int y = 0; y < grid.getHeight(); y++) {
            for (int x = 0; x < grid.getWidth(); x++) {
                char piece = grid.get(x, y);
                cost += getPieceCost(piece) * (1 + y + 1000 * x);
            }
        }

        return cost;
    }

    public static int partTwo(ArrayList<String> input) {
        return -1;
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
