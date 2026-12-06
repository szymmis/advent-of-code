
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class MainTest {

    @Test
    public void testPartOne() {
        String input = """
7-8
6-9,8
1-4,6
5-7,6,2
9-2,4
3-1
8-3""";
        assertEquals(6, Main.partOne(new ArrayList<>(List.of(input.split("\n")))));
    }

    @Test
    public void testPartTwo() {
        String input = """
7-8
6-9,8
1-4,6
5-7,6,2
9-2,4
3-1
8-3""";
        assertEquals("12,22", Main.partTwo(new ArrayList<>(List.of(input.split("\n"))), "7"));
    }
}
