import java.util.ArrayList;

public class Grid {
    char[][] grid;

    public Grid(ArrayList<String> input) {
        this.grid = new char[input.size()][input.get(0).length()];

        for (int y = 0; y < grid.length; y++) {
            for (int x = 0; x < grid[y].length; x++) {
                grid[y][x] = input.get(y).charAt(x);
            }
        }
    }

    public void print() {
        for (int y = 0; y < grid.length; y++) {
            System.out.println(grid[y]);
        }
    }

    public char get(int x, int y) {
        return this.grid[y][x];
    }

    public char get(Vector2 pos) {
        return this.get(pos.getX(), pos.getY());
    }

    public char getOrDefault(int x, int y, char defaultChar) {
        if (!this.inBounds(x, y)) {
            return defaultChar;
        }

        return this.get(x, y);
    }

    public char getOrDefault(Vector2 pos, char defaultChar) {
        if (!this.inBounds(pos)) {
            return defaultChar;
        }

        return this.get(pos);
    }

    public void set(int x, int y, char c) {
        this.grid[y][x] = c;
    }

    public void set(Vector2 pos, char c) {
        this.set(pos.getX(), pos.getY(), c);
    }

    public boolean inBounds(int x, int y) {
        return x >= 0 && x < this.getWidth() && y >= 0 && y < this.getHeight();
    }

    public boolean inBounds(Vector2 pos) {
        return this.inBounds(pos.getX(), pos.getY());
    }

    public boolean charAtEquals(int x, int y, char c) {
        if (!this.inBounds(x, y)) {
            return false;
        }

        return this.get(x, y) == c;
    }

    public boolean charAtEquals(Vector2 pos, char c) {
        return this.charAtEquals(pos.getX(), pos.getY(), c);
    }

    public int getWidth() {
        return this.grid[0].length;
    }

    public int getHeight() {
        return this.grid.length;
    }

}
