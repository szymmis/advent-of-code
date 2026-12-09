import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class MainTest {
    @Test
    public void testPartOne() {
        String input = """
Seed: abcde
Password start: 60
Password length: 8""";
        assertEquals("dceacbed", Main.partOne(new ArrayList<>(List.of(input.split("\n")))));
    }

    @Test
    public void testPartTwo() {
        String input = """
Seed: abcde
Password start: 60
Password length: 8""";
        assertEquals("edebcaac", Main.partTwo(new ArrayList<>(List.of(input.split("\n")))));
    }
}
