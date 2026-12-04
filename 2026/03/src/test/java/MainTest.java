import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class MainTest {
    @Test
    public void testPartOne() {
        assertEquals(2, Main.partOne(new ArrayList<>(List.of("""
#..#
.##.
.##.
#..#""".split("\n")))));

        assertEquals(5, Main.partOne(new ArrayList<>(List.of("""
#.#.#
.....
#.#.#
.....
#.#.#""".split("\n")))));
        
        assertEquals(30, Main.partOne(new ArrayList<>(List.of("""
#####
#####
#####
#####
#####""".split("\n")))));
    }

    @Test
    public void testPartTwo() {
        assertEquals(1, Main.partTwo(new ArrayList<>(List.of("""
.#...
....#
.....
#....
...#.""".split("\n")))));
        
        assertEquals(5, Main.partTwo(new ArrayList<>(List.of("""
#.###
.##.#
##.##
.#.#.
.##.#""".split("\n"))))); 

        assertEquals(196, Main.partTwo(new ArrayList<>(List.of("""
#######
#######
#######
#######
#######
#######
#######""".split("\n"))))); 
    }
}
