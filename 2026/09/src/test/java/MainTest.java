import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class MainTest {
    @Test
    public void testPartOne() {
        String input = """
...#..
......
F...F.
L..7..
......
...#..""";
        assertEquals(290521, Main.partOne(new ArrayList<>(List.of(input.split("\n")))));

        input = """
..........
.|.F..|...
..|....-..
...L.F-..J
L...#...-.
.....-...|
..7#L..|..
|.........
..||..-.-.
..........""";
        assertEquals(1853455, Main.partOne(new ArrayList<>(List.of(input.split("\n")))));
    }

    @Test
    public void testPartTwo() {
        String input = """
...#..
......
F...F.
L..7..
......
...#..""";
        assertEquals(290521, Main.partTwo(new ArrayList<>(List.of(input.split("\n")))));

        input = """
..........
.|.F..|...
..|....-..
...L.F-..J
L...#...-.
.....-...|
..7#L..|..
|.........
..||..-.-.
..........""";
        assertEquals(2663193, Main.partOne(new ArrayList<>(List.of(input.split("\n")))));
    }
}
