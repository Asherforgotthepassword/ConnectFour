import java.util.*;

public class Board {
    private List<Stack<Token>> board;

    public Board() {
        board = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            board.add(new Stack<Token>());
        }
    }

    // TODO: ??? priya wat dis do
    public String getEmptyCol() { return ""; }

    public boolean isFull() {
        for (int i = 0; i < board.size(); i++) {
            if (!isColumnFull(i)) return false;
        }
        return true;
    }

    public boolean push(int col, Token token) { return false; }

    public Token pop(int col){
        //
        return null;
    }
    public Token getToken(int row, int col){
        //
        return null;
    }
    public int getHeight(int col){
        //
        return col;
    }

    public boolean isColumnFull(int col) { return board.get(col).size() == 6; }

    public void clear(){ }

    @Override
    public String toString(){
        String result = "";

        for (int i = 0; i < board.getFirst().size(); i++) {
            for (int j = 0; j < board.size(); j++) {
                Iterator<Token> iterator = board.get(i).iterator();
                for (int k = 0; k < i; k++) { iterator.next(); }
                result += iterator.next() + " ";
            }
            result += "\n";
        }

        return result;
    }
}
