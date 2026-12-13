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


    public boolean push(int col, Token token){
        //
        return false;
    }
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
    public boolean isValidColumn(int col){
        //
        return false;
    }
    public boolean isColumnFull(int col){
        //
        return false;
    }

    public void clear(){
        //
    }
    public Iterator<Stack<Token>> iterator(){
        //
        return null;
    }
    @Override
    public String toString(){
        //
        return "";
    }
}
