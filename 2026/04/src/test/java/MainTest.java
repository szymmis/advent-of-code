import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class MainTest {
    @Test
    public void testPartOne() {
        assertEquals(3, Main.partOne(new ArrayList<>(List.of("rgbrgbrgbr".split("\n")))));
        assertEquals(2, Main.partOne(new ArrayList<>(List.of("?rv".split("\n")))));
        assertEquals(5, Main.partOne(new ArrayList<>(List.of("o??v???y".split("\n")))));
        assertEquals(4, Main.partOne(new ArrayList<>(List.of("??bg?v??".split("\n")))));
        assertEquals(1, Main.partOne(new ArrayList<>(List.of("??b?????".split("\n")))));
        assertEquals(1, Main.partOne(new ArrayList<>(List.of("???".split("\n")))));
    }

    @Test
    public void testPartTwo() {
        String input = """
rro??
?g
?g???
??r?????
??g?
??
yy?v?o
???v
b?g??
?y??v?or
????r?o
??
?????
?r??v?r""";
        assertEquals(16, Main.partTwo(new ArrayList<>(List.of(input.split("\n")))));
    }
}
