package lib;

import java.util.Arrays;

public class Equation {
    private Coefficient[] coefficients;
    private int x;
    private int y;

    private Equation(Coefficient[] coefficients, int x, int y) {
        this.coefficients = coefficients;
        this.x = x;
        this.y = y;
    }

    public static Equation parse(String s) {
        String[] parts = s.split(" is ");
        String id = parts[0];
        String position = parts[1];

        if (position.startsWith("at ")) {
            String[] coords = position.substring(3).split(",");
            return new Equation(new Coefficient[] { new Coefficient(id, 1) }, Integer.parseInt(coords[0]),
                    Integer.parseInt(coords[1]));
        }

        if (position.contains(" from ")) {
            parts = position.split(" from ");
            String[] coords = parts[0].split(",");
            String from = parts[1];
            return new Equation(new Coefficient[] { new Coefficient(id, 1), new Coefficient(from, -1) },
                    Integer.parseInt(coords[0]),
                    Integer.parseInt(coords[1]));
        }

        if (position.contains("between ")) {
            String[] ids = position.substring("between ".length()).split(" and ");
            return new Equation(new Coefficient[] { new Coefficient(id, 2), new Coefficient(ids[0], -1),
                    new Coefficient(ids[1], -1) }, 0, 0);
        }

        throw new Error("Cannot parse equation " + s);
    }

    public Coefficient[] getCoefficients() {
        return coefficients;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public String toString() {
        return Arrays.toString(coefficients);
    }

}
