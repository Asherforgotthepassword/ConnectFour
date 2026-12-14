public class ComputerPlayer implements Player {
    public ComputerPlayer(){
        //
    }
    public int chooseColumn(Board board){
        return -1;
    }

    public int findWinningColumn(Board board, Token t){
        return -1;
    }

    public int randomValidColumn(Board board){
        return -1;
    }

    public Token getToken(){
        return null;
    }

    public String getName(){
        return "";
    }

    @Override
    public void playTurn() {

    }
}
