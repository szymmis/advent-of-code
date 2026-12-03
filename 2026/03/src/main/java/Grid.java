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

    public char set(int x, int y, char c) {
        return this.grid[y][x] = c;
    }

    public int getWidth() {
        return this.grid[0].length;
    }

    public int getHeight() {
        return this.grid.length;
    }

}
