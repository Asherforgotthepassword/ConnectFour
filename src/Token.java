public class Token {
    private final String name;

    public Token(String name) { this.name = name; }

    public String getName() { return name; }

    @Override
    public String toString() { return ""; } // needs to return ASCII art
}
