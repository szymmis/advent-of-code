
public interface Button {

    public int call(int value);

    static Button parse(String s) {
        if (s.length() == 3) {
            return new AppendButton(s.charAt(1) - '0');
        }

        if (s.length() == 4 && s.charAt(1) == '*') {
            return new MultiplyButton(s.charAt(2) - '0');
        }

        if (s.length() == 4 && s.charAt(1) == '/') {
            return new DivideButton(s.charAt(2) - '0');
        }

        if (s.length() == 6 && s.charAt(2) == '-' && s.charAt(3) == '>') {
            return new ReplaceButton(Character.toString(s.charAt(1)), Character.toString(s.charAt(4)));
        }

        if (s.equals("[oct]")) {
            return new OctalButton();
        }

        if (s.equals("[bksp]")) {
            return new BackspaceButton();
        }

        throw new Error("Unknown instruction " + s);
    }
}

class AppendButton implements Button {

    private final int value;

    public AppendButton(int value) {
        this.value = value;
    }

    @Override
    public int call(int value) {
        if (value == 0) {
            return this.value;
        }

        int result = value * 10 + this.value;

        if (result >= 10000) {
            return value;
        }

        return result;
    }

    @Override
    public String toString() {
        return String.format("[%s]", this.value);
    }

}

class MultiplyButton implements Button {

    private final int value;

    public MultiplyButton(int value) {
        this.value = value;
    }

    @Override
    public int call(int value) {
        int result = value * this.value;

        if (result >= 10000) {
            return value;
        }

        return result;
    }

    @Override
    public String toString() {
        return String.format("[*%s]", this.value);
    }

}

class DivideButton implements Button {

    private final int value;

    public DivideButton(int value) {
        this.value = value;
    }

    public int call(int value) {
        if (value == 0) {
            return 0;
        }

        return value / this.value;
    }

    @Override
    public String toString() {
        return String.format("[/%s]", this.value);
    }

}

class ReplaceButton implements Button {

    private final String from;
    private final String to;

    public ReplaceButton(String from, String to) {
        this.from = from;
        this.to = to;
    }

    public int call(int value) {
        return Integer.parseInt(Integer.toString(value).replaceAll(this.from, this.to));
    }

    @Override
    public String toString() {
        return String.format("[%s->%s]", this.from, this.to);
    }
}

class OctalButton implements Button {

    public int call(int value) {
        String result = Integer.toString(value, 8);

        if (result.length() >= 5) {
            return value;
        }

        return Integer.parseInt(result);
    }

    @Override
    public String toString() {
        return "[oct]";
    }

}

class BackspaceButton implements Button {

    public int call(int value) {
        String s = Integer.toString(value);
        if (s.length() == 1) {
            return 0;
        }
        return Integer.parseInt(s.substring(0, s.length() - 1));
    }

    @Override
    public String toString() {
        return "[bksp]";
    }

}
