
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPartOne() {
        String input = "[9] [*9] [/2] [1->9] [oct] [bksp]";
        assertEquals(4268, Main.partOne(new ArrayList<>(List.of(input.split("\n")))));
    }

    @Test
    public void testPartTwo() {
        String input = "[9] [*9] [/2] [1->9] [oct] [bksp]";
        assertEquals(35332647, Main.partTwo(new ArrayList<>(List.of(input.split("\n")))));
    }
}
