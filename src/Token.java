/**
 * Simulates a ConnectFour token that is either an "Arie" or "Nithya" token.
 */
public class Token {
    private final String name; // "Arie" or "Nithya"

    public Token(String name) { this.name = name; }

    /**
     * Returns the name of the token.
     * @return "Arie" or "Nithya" depending on the token's type
     */
    public String getName() { return name; }

    /**
     * Returns a String representation of the token.
     * @return a string representation of the token
     */
    @Override
    public String toString() { return ""; } // needs to return ASCII art
}
