/**
 * Simulates a ConnectFour token that is either an "Arie" or "Nithya" token.
 * Tokens are immutable: a token's name never changes after it is created.
 */
public class Token {
    private final String name; // "Arie" or "Nithya"

    /**
     * Creates a token with the given name.
     * @param name the token's type ("Arie" or "Nithya")
     */
    public Token(String name) {
        this.name = name;
    }

    /**
     * Returns the name of the token.
     * @return "Arie" or "Nithya" depending on the token's type
     */
    public String getName() { return name; }

    /**
     * Returns the symbol shown on the board: the first letter of the name, e.g. "A" or "N".
     * @return a one-letter representation of the token
     */
    @Override
    public String toString() {
        return (name == null || name.isEmpty()) ? "?" : name.substring(0, 1).toUpperCase();
    }
}
