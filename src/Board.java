import java.util.*;

public class Board implements Iterable {
    private List<Stack<Token>> board;

    public Board() {
        board = new ArrayList<>();
    }

    public String getEmptyCol(){
        return "";
    }

    public boolean isFull(){
        return false;
    }

    @Override
    public Iterator iterator() {
        return board.iterator();
    }
}
