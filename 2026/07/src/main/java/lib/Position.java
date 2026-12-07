package lib;

import java.util.HashMap;

public interface Position {

    public static Position parse(String position) {
        if (position.startsWith("at ")) {
            String[] coords = position.substring(3).split(",");
            return new StaticPosition(new Vector2(Integer.parseInt(coords[0]), Integer.parseInt(coords[1])));
        }

        if (position.contains(" from ")) {
            String[] parts = position.split(" from ");
            String[] coords = parts[0].split(",");
            String id = parts[1];
            return new RelativePosition(id, new Vector2(Integer.parseInt(coords[0]), Integer.parseInt(coords[1])));
        }

        if (position.contains("between ")) {
            String[] ids = position.substring("between ".length()).split(" and ");
            return new BetweenPosition(ids[0], ids[1]);
        }

        throw new Error("Unknown position " + position);
    }

    public Vector2 resolve(HashMap<String, Position> positions);
}

class StaticPosition implements Position {

    private Vector2 pos;

    public StaticPosition(Vector2 pos) {
        this.pos = pos;
    }

    public Vector2 resolve(HashMap<String, Position> positions) {
        return this.pos;
    }
}

class RelativePosition implements Position {

    private String from;
    private Vector2 offset;

    public RelativePosition(String from, Vector2 offset) {
        this.from = from;
        this.offset = offset;
    }

    public Vector2 resolve(HashMap<String, Position> positions) {
        return positions.get(this.from).resolve(positions).add(this.offset);
    }
}

class BetweenPosition implements Position {

    private String a;
    private String b;

    public BetweenPosition(String a, String b) {
        this.a = a;
        this.b = b;
    }

    public Vector2 resolve(HashMap<String, Position> positions) {
        Vector2 vecA = positions.get(this.a).resolve(positions);
        Vector2 vecB = positions.get(this.b).resolve(positions);

        Vector2 difference = new Vector2((vecB.getX() - vecA.getX()) / 2, (vecB.getY() - vecA.getY()) / 2);

        return vecA.add(difference);
    }
}
