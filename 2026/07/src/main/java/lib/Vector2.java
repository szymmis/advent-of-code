package lib;

public class Vector2 {

    private int x;
    private int y;

    public Vector2(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Vector2 add(int x, int y) {
        return new Vector2(this.getX() + x, this.getY() + y);
    }

    public Vector2 add(Vector2 v) {
        return new Vector2(this.getX() + v.getX(), this.getY() + v.getY());
    }

    public Vector2 sub(int x, int y) {
        return new Vector2(this.getX() - x, this.getY() - y);
    }

    public Vector2 sub(Vector2 v) {
        return new Vector2(this.getX() - v.getX(), this.getY() - v.getY());
    }

    @Override
    public String toString() {
        return String.format("(%s, %s)", this.x, this.y);
    }

    public void print() {
        System.out.println(this.toString());
    }

}
