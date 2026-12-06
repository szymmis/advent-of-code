
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Main {

    static int getShortestPath(Light start, Light end) {
        HashSet<Light> visited = new HashSet<>();
        ArrayList<Light> unvisited = new ArrayList<>();
        HashMap<Light, Integer> distances = new HashMap<>();
        unvisited.add(start);
        distances.put(start, 0);

        while (!unvisited.isEmpty()) {
            Light l = unvisited.removeFirst();
            visited.add(l);

            if (l == end) {
                return distances.get(l);
            }

            for (Light neighbour : l.getConnections()) {
                if (visited.contains(neighbour)) {
                    continue;
                }

                if (!unvisited.contains(neighbour)) {
                    unvisited.add(neighbour);
                }

                if (distances.get(l) + 1 < distances.getOrDefault(neighbour, Integer.MAX_VALUE)) {
                    distances.put(neighbour, distances.getOrDefault(l, Integer.MAX_VALUE) + 1);
                }
            }
        }

        return -1;
    }

    public static int partOne(ArrayList<String> input) {
        HashMap<String, Light> lights = new HashMap<>();

        for (String line : input) {
            String[] s = line.split("-");

            String id = s[0];
            Light light = lights.getOrDefault(id, new Light(id));

            for (String neighbourId : s[1].split(",")) {
                if (!lights.containsKey(neighbourId)) {
                    Light neighbour = new Light(neighbourId);
                    lights.put(neighbourId, neighbour);
                }

                light.connect(lights.get(neighbourId));
                lights.get(neighbourId).connect(light);
            }

            lights.put(light.getId(), light);
        }

        ArrayList<Light> corners = new ArrayList<>();

        for (Light l : lights.values()) {
            if (l.isCorner()) {
                corners.add(l);
            }
        }

        for (Light l : lights.values()) {
            if (l.isEdge()) {
                continue;
            }

            int path = getShortestPath(l, corners.get(0));

            if (path > 0 && getShortestPath(l, corners.get(1)) == path && getShortestPath(l, corners.get(2)) == path && getShortestPath(l, corners.get(3)) == path) {
                return Integer.parseInt(l.getId());
            }
        }

        return -1;
    }

    public static String partTwo(ArrayList<String> input, String goalId) {
        return "-1";
    }

    public static void main(String[] args) {
        File input = new File("input.txt");
        ArrayList<String> lines = new ArrayList<>();

        try (Scanner reader = new Scanner(input)) {
            while (reader.hasNextLine()) {
                lines.add(reader.nextLine());
            }

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        System.out.println("Part One: " + partOne(lines));
        System.out.println("Part Two: " + partTwo(lines, "2026"));
    }
}
