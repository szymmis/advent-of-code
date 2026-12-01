import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class MainTest {
    @Test
    public void testPartOne() {
        String input = """
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76""";
        assertEquals(186276, Main.partOne(new ArrayList<>(List.of(input.split("\n")))));
    }

    @Test
    public void testPartTwo() {
        String input = """
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76""";
        assertEquals(193050, Main.partTwo(new ArrayList<>(List.of(input.split("\n")))));
    }
}
