package lib;

public class Coefficient {
    private String id;
    private int value;

    public Coefficient(String id, int value) {
        this.id = id;
        this.value = value;
    }

    public String getId() {
        return id;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.format("%s * %s", this.value, this.id);
    }

}
