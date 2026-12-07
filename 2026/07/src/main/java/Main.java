
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import lib.*;

public class Main {

    public static String partOne(ArrayList<String> input) {
        HashMap<String, Position> positions = new HashMap<>();

        for (String line : input) {
            String[] parts = line.split(" is ");
            String id = parts[0];

            positions.put(id, Position.parse(parts[1]));
        }

        Vector2 shovel = positions.get("SHOVEL").resolve(positions);

        return String.format("%s,%s", shovel.getX(), shovel.getY());
    }

    public static String partTwo(ArrayList<String> input) {
        ArrayList<String> columns = new ArrayList<>();
        ArrayList<Equation> equations = new ArrayList<>();

        for (String line : input) {
            Equation equation = Equation.parse(line);
            equations.add(equation);
            for (Coefficient coefficient : equation.getCoefficients()) {
                if (!columns.contains(coefficient.getId())) {
                    columns.add(coefficient.getId());
                }
            }
        }

        columns.add("x");
        columns.add("y");

        float[][] matrix = new float[equations.size()][columns.size()];

        for (int i = 0; i < equations.size(); i++) {
            Equation equation = equations.get(i);

            for (Coefficient coefficient : equation.getCoefficients()) {
                matrix[i][columns.indexOf(coefficient.getId())] = coefficient.getValue();
            }

            matrix[i][columns.indexOf("x")] = equation.getX();
            matrix[i][columns.indexOf("y")] = equation.getY();
        }

        int currentRow = 0;
        outer: for (int column = 0; column < columns.size() - 2; column++) {
            int pivotRow = currentRow;

            for (int row = currentRow; row < equations.size(); row++) {
                if (matrix[row][column] != 0) {
                    pivotRow = row;
                    break;
                }

                if (row == equations.size() - 1) {
                    continue outer;
                }
            }

            float[] temp = matrix[currentRow];
            matrix[currentRow] = matrix[pivotRow];
            matrix[pivotRow] = temp;

            float divisor = matrix[currentRow][column];
            for (int c = 0; c < columns.size(); c++) {
                matrix[currentRow][c] /= divisor;
            }

            for (int r = 0; r < equations.size(); r++) {
                if (r == currentRow) {
                    continue;
                }

                float factor = matrix[r][column];
                for (int c = 0; c < columns.size(); c++) {
                    matrix[r][c] -= factor * matrix[currentRow][c];
                }
            }

            currentRow++;
        }

        for (int row = 0; row < matrix.length; row++) {
            if (matrix[row][columns.indexOf("X")] == 1.0) {
                return ((int) (matrix[row][columns.indexOf("x")]) + "," + ((int) matrix[row][columns.indexOf("y")]));
            }
        }

        throw new Error("Could not determine position of X");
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
