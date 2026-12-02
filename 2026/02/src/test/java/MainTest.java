import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class MainTest {
    @Test
    public void testPartOne() {
        assertEquals(16, Main.partOne(new ArrayList<>(List.of("obbvb".split("\n")))));
        assertEquals(11, Main.partOne(new ArrayList<>(List.of("roygbv".split("\n")))));
        assertEquals(30, Main.partOne(new ArrayList<>(List.of("vbgyor".split("\n")))));
        assertEquals(35, Main.partOne(new ArrayList<>(List.of("vvvvvv".split("\n")))));
    }

    @Test
    public void testPartTwo() {
        assertEquals(32, Main.partTwo(new ArrayList<>(List.of("rybryb".split("\n")))));
        // assertEquals(33, Main.partTwo(new
        // ArrayList<>(List.of("vrvbvg".split("\n")))));
        // assertEquals(55, Main.partTwo(new
        // ArrayList<>(List.of("groovyyoyo".split("\n")))));
        // assertEquals(103, Main.partTwo(new
        // ArrayList<>(List.of("roygbvroygbvroygbv".split("\n")))));
    }
}
