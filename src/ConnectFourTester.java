import java.util.Random;

/**
 * Automated tests for ConnectFour. Runs with no user input:
 * each test prints PASS or FAIL, followed by a total.
 */
public class ConnectFourTester {
    private static int passed = 0;
    private static int failed = 0;

    private static final String A = "Arie";
    private static final String N = "Nithya";

    /** A full game with no winner (column numbers 0–6, players alternate starting with Arie). */
    private static final int[] DRAW_GAME = {
            4, 1, 6, 3, 6, 2, 1, 6, 1, 6, 4, 5, 1, 3, 6, 5, 6, 1, 1, 5, 5,
            2, 4, 5, 0, 0, 5, 4, 3, 2, 4, 3, 3, 4, 2, 0, 3, 2, 2, 0, 0, 0
    };

    /** A full game where the 42nd move (filling the last cell) wins. */
    private static final int[] LAST_CELL_WIN_GAME = {
            5, 4, 2, 0, 4, 5, 4, 1, 4, 0, 1, 6, 5, 4, 0, 2, 1, 5, 5, 2, 5,
            4, 6, 3, 0, 1, 2, 2, 1, 2, 1, 0, 3, 3, 6, 3, 0, 3, 6, 6, 6, 3
    };

    public static void main(String[] args) {
        // Board (ArrayList of Stacks)
        testDropLandsInBottomRow();
        testTokensStackInColumn();
        testFullColumnRejected();
        testInvalidColumnsRejected();
        testEmptyBoardNotFull();
        testFilledBoardIsFull();
        testPopRemovesTopToken();
        testPopEmptyColumnReturnsNull();
        testGetTokenOutOfBoundsIsNull();
        testToStringEmptyAndUneven();
        testIteratorVisitsAllColumns();

        // Token
        testTokenNameAndToString();

        // Win checking
        testHorizontalWin();
        testVerticalWin();
        testDiagonalUpRightWin();
        testDiagonalUpLeftWin();
        testWinAtEdges();
        testThreeInARowIsNotWin();
        testMixedTokensIsNotWin();
        testWinFromMiddleOfLine();

        // Undo / redo (two Stacks)
        testUndoRestoresBoard();
        testUndoSwitchesTurnBack();
        testUndoWithNoMoves();
        testUndoAfterWinReopensGame();
        testRedoReplaysMove();
        testRedoWithNothingToRedo();
        testNewDropClearsRedo();

        // Game
        testPlayersAlternate();
        testInvalidDropKeepsTurn();
        testFullBoardIsDraw();
        testWinOnLastCellIsWinNotDraw();
        testNoDropsAfterGameOver();
        testResetClearsEverything();

        // Players
        testParseValidInput();
        testParseCommands();
        testParseBadInput();
        testComputerTakesWin();
        testComputerBlocks();
        testComputerPrefersWinOverBlock();
        testComputerNeverPicksFullColumn();
        testComputerLeavesBoardUnchanged();

        System.out.println("\n" + passed + " passed, " + failed + " failed");
    }

    // ---------- helpers ----------

    /** Records and prints one result. */
    private static void check(boolean condition, String testName) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + testName);
        } else {
            failed++;
            System.out.println("FAIL  " + testName);
        }
    }

    /** A player that is never asked for input; tests call game.drop directly. */
    private static Player testPlayer(String tokenName) {
        return new Player() {
            public int chooseColumn(Board board) { return -1; }
            public String getName() { return tokenName; }
            public String getTokenName() { return tokenName; }
        };
    }

    /** A new game: Arie moves first, Nithya second. */
    private static ConnectFour newGame() {
        return new ConnectFour(testPlayer(A), testPlayer(N));
    }

    /** Plays a list of columns, alternating players. Returns the result of the last drop. */
    private static ConnectFour.Result play(ConnectFour game, int... columns) {
        ConnectFour.Result result = null;
        for (int col : columns) result = game.drop(col);
        return result;
    }

    /** Counts the tokens on a game's board. */
    private static int moves(ConnectFour game) {
        int total = 0;
        for (java.util.Stack<Token> column : game.getBoard()) total += column.size();
        return total;
    }

    /** Fills a board completely with alternating tokens (no win checks needed). */
    private static Board fullBoard() {
        Board b = new Board();
        for (int col = 0; col < Board.COLS; col++) {
            for (int row = 0; row < Board.ROWS; row++) {
                b.push(col, (row + col) % 2 == 0 ? A : N);
            }
        }
        return b;
    }

    // ---------- Board ----------

    private static void testDropLandsInBottomRow() {
        Board b = new Board();
        b.push(3, A);
        check(A.equals(b.getToken(0, 3).getName()) && b.getHeight(3) == 1, "dropLandsInBottomRow");
    }

    private static void testTokensStackInColumn() {
        Board b = new Board();
        b.push(2, A);
        b.push(2, N);
        check(b.getToken(0, 2).getName().equals(A) && b.getToken(1, 2).getName().equals(N),
                "tokensStackInColumn");
    }

    private static void testFullColumnRejected() {
        Board b = new Board();
        for (int i = 0; i < Board.ROWS; i++) b.push(0, A);
        check(b.isColumnFull(0) && !b.push(0, N) && b.getHeight(0) == Board.ROWS, "fullColumnRejected");
    }

    private static void testInvalidColumnsRejected() {
        Board b = new Board();
        check(!b.push(-1, A) && !b.push(7, A) && b.isColumnFull(-1) && b.isColumnFull(7)
                && !b.isColumnFull(0) && !b.isColumnFull(6), "invalidColumnsRejected");
    }

    private static void testEmptyBoardNotFull() {
        check(!new Board().isFull(), "emptyBoardNotFull");
    }

    private static void testFilledBoardIsFull() {
        Board b = fullBoard();
        boolean almost;
        b.pop(6);
        almost = !b.isFull();               // one cell missing → not full
        b.push(6, A);
        check(almost && b.isFull(), "filledBoardIsFull");
    }

    private static void testPopRemovesTopToken() {
        Board b = new Board();
        b.push(4, A);
        b.push(4, N);
        Token removed = b.pop(4);
        check(removed != null && removed.getName().equals(N) && b.getHeight(4) == 1
                && b.getToken(1, 4) == null, "popRemovesTopToken");
    }

    private static void testPopEmptyColumnReturnsNull() {
        Board b = new Board();
        check(b.pop(0) == null && b.pop(-1) == null && b.pop(7) == null, "popEmptyColumnReturnsNull");
    }

    private static void testGetTokenOutOfBoundsIsNull() {
        Board b = new Board();
        b.push(0, A);
        check(b.getToken(1, 0) == null && b.getToken(-1, 0) == null && b.getToken(0, -1) == null
                && b.getToken(0, 7) == null && b.getToken(6, 0) == null, "getTokenOutOfBoundsIsNull");
    }

    private static void testToStringEmptyAndUneven() {
        Board b = new Board();
        String[] empty = b.toString().split("\n");
        b.push(0, A);
        b.push(0, N);
        b.push(3, A);
        String[] lines = b.toString().split("\n");   // used to crash with different column heights

        // Layout: border, then (row, border) for each of the 6 rows, then the column numbers.
        String border = "+---+---+---+---+---+---+---+";
        String bottomRow = lines[1 + 2 * (Board.ROWS - 1)];
        String secondRow = lines[1 + 2 * (Board.ROWS - 2)];
        check(empty.length == 2 * Board.ROWS + 2
                && empty[0].equals(border) && empty[1].equals("|   |   |   |   |   |   |   |")
                && bottomRow.equals("| A |   |   | A |   |   |   |")
                && secondRow.equals("| N |   |   |   |   |   |   |")
                && lines[lines.length - 1].trim().startsWith("1   2   3"), "toStringEmptyAndUneven");
    }

    private static void testIteratorVisitsAllColumns() {
        Board b = new Board();
        b.push(1, A);
        int columns = 0, tokens = 0;
        for (java.util.Stack<Token> column : b) {
            columns++;
            tokens += column.size();
        }
        check(columns == Board.COLS && tokens == 1, "iteratorVisitsAllColumns");
    }

    // ---------- Token ----------

    private static void testTokenNameAndToString() {
        Token a = new Token(A), n = new Token(N);
        check(a.getName().equals(A) && n.getName().equals(N)
                && a.toString().equals("A") && n.toString().equals("N"), "tokenNameAndToString");
    }

    // ---------- Win checking ----------

    private static void testHorizontalWin() {
        Board b = new Board();
        for (int col = 0; col < 4; col++) b.push(col, A);
        check(ConnectFour.checkWin(b, 3) && ConnectFour.checkWin(b, 0), "horizontalWin");
    }

    private static void testVerticalWin() {
        Board b = new Board();
        for (int i = 0; i < 4; i++) b.push(2, N);
        check(ConnectFour.checkWin(b, 2), "verticalWin");
    }

    private static void testDiagonalUpRightWin() {
        // A at (0,0), (1,1), (2,2), (3,3) with N filler underneath
        Board b = new Board();
        b.push(0, A);
        b.push(1, N); b.push(1, A);
        b.push(2, N); b.push(2, N); b.push(2, A);
        b.push(3, N); b.push(3, N); b.push(3, N); b.push(3, A);
        check(ConnectFour.checkWin(b, 3), "diagonalUpRightWin");
    }

    private static void testDiagonalUpLeftWin() {
        // A at (0,6), (1,5), (2,4), (3,3)
        Board b = new Board();
        b.push(6, A);
        b.push(5, N); b.push(5, A);
        b.push(4, N); b.push(4, N); b.push(4, A);
        b.push(3, N); b.push(3, N); b.push(3, N); b.push(3, A);
        check(ConnectFour.checkWin(b, 3), "diagonalUpLeftWin");
    }

    private static void testWinAtEdges() {
        Board right = new Board();
        for (int col = 3; col < 7; col++) right.push(col, A);       // touches right edge
        Board top = new Board();
        top.push(6, N); top.push(6, N);
        for (int i = 0; i < 4; i++) top.push(6, A);                  // rows 2–5 of last column
        check(ConnectFour.checkWin(right, 6) && ConnectFour.checkWin(top, 6), "winAtEdges");
    }

    private static void testThreeInARowIsNotWin() {
        Board b = new Board();
        for (int col = 0; col < 3; col++) b.push(col, A);
        for (int i = 0; i < 3; i++) b.push(5, N);
        check(!ConnectFour.checkWin(b, 2) && !ConnectFour.checkWin(b, 5), "threeInARowIsNotWin");
    }

    private static void testMixedTokensIsNotWin() {
        Board b = new Board();
        b.push(0, A); b.push(1, A); b.push(2, N); b.push(3, A);
        check(!ConnectFour.checkWin(b, 3), "mixedTokensIsNotWin");
    }

    private static void testWinFromMiddleOfLine() {
        Board b = new Board();
        b.push(0, A); b.push(1, A); b.push(3, A);
        b.push(2, A);                         // fills the gap in A A _ A
        check(ConnectFour.checkWin(b, 2), "winFromMiddleOfLine");
    }

    // ---------- Undo / redo ----------

    private static void testUndoRestoresBoard() {
        ConnectFour g = newGame();
        play(g, 3, 3);
        boolean undone = g.undo();
        check(undone && g.getBoard().getHeight(3) == 1 && moves(g) == 1, "undoRestoresBoard");
    }

    private static void testUndoSwitchesTurnBack() {
        ConnectFour g = newGame();
        play(g, 0);                           // Arie moved, now Nithya's turn
        g.undo();
        check(g.getCurrentPlayer().getTokenName().equals(A), "undoSwitchesTurnBack");
    }

    private static void testUndoWithNoMoves() {
        ConnectFour g = newGame();
        check(!g.undo() && g.getCurrentPlayer().getTokenName().equals(A), "undoWithNoMoves");
    }

    private static void testUndoAfterWinReopensGame() {
        ConnectFour g = newGame();
        play(g, 0, 6, 1, 6, 2, 6, 3);         // Arie wins along the bottom
        boolean wasOver = g.gameOver();
        g.undo();
        check(wasOver && !g.gameOver() && g.getWinner() == null
                && g.getCurrentPlayer().getTokenName().equals(A), "undoAfterWinReopensGame");
    }

    private static void testRedoReplaysMove() {
        ConnectFour g = newGame();
        play(g, 2, 5);
        g.undo();
        boolean redone = g.redo();
        check(redone && g.getBoard().getToken(0, 5) != null
                && g.getBoard().getToken(0, 5).getName().equals(N)
                && g.getCurrentPlayer().getTokenName().equals(A), "redoReplaysMove");
    }

    private static void testRedoWithNothingToRedo() {
        ConnectFour g = newGame();
        play(g, 1);
        check(!g.redo() && moves(g) == 1, "redoWithNothingToRedo");
    }

    private static void testNewDropClearsRedo() {
        ConnectFour g = newGame();
        play(g, 1, 2);
        g.undo();
        g.drop(4);                            // a new move replaces the undone one
        check(!g.redo(), "newDropClearsRedo");
    }

    // ---------- Game ----------

    private static void testPlayersAlternate() {
        ConnectFour g = newGame();
        String first = g.getCurrentPlayer().getTokenName();
        g.drop(0);
        String second = g.getCurrentPlayer().getTokenName();
        g.drop(0);
        String third = g.getCurrentPlayer().getTokenName();
        check(first.equals(A) && second.equals(N) && third.equals(A), "playersAlternate");
    }

    private static void testInvalidDropKeepsTurn() {
        ConnectFour g = newGame();
        ConnectFour.Result r = g.drop(9);
        check(r == ConnectFour.Result.INVALID && g.getCurrentPlayer().getTokenName().equals(A)
                && moves(g) == 0, "invalidDropKeepsTurn");
    }

    private static void testFullBoardIsDraw() {
        ConnectFour g = newGame();
        ConnectFour.Result r = play(g, DRAW_GAME);
        check(r == ConnectFour.Result.DRAW && g.gameOver() && g.getWinner() == null,
                "fullBoardIsDraw");
    }

    private static void testWinOnLastCellIsWinNotDraw() {
        ConnectFour g = newGame();
        ConnectFour.Result r = play(g, LAST_CELL_WIN_GAME);
        check(r == ConnectFour.Result.WIN && g.getBoard().isFull() && g.getWinner() != null, "winOnLastCellIsWinNotDraw");
    }

    private static void testNoDropsAfterGameOver() {
        ConnectFour g = newGame();
        play(g, 0, 6, 0, 6, 0, 6, 0);         // Arie wins vertically
        int moves = moves(g);
        check(g.drop(3) == ConnectFour.Result.INVALID && moves(g) == moves,
                "noDropsAfterGameOver");
    }

    private static void testResetClearsEverything() {
        ConnectFour g = newGame();
        play(g, 0, 6, 0, 6, 0, 6, 0);
        g.reset();
        check(!g.gameOver() && moves(g) == 0 && !g.undo() && !g.redo()
                        && g.getBoard().getHeight(0) == 0 && g.getCurrentPlayer().getTokenName().equals(A),
                "resetClearsEverything");
    }

    // ---------- Players ----------

    private static void testParseValidInput() {
        HumanPlayer h = new HumanPlayer("Test", A, null);
        check(h.parseInput("1") == 0 && h.parseInput("7") == 6 && h.parseInput(" 4 ") == 3,
                "parseValidInput");
    }

    private static void testParseCommands() {
        HumanPlayer h = new HumanPlayer("Test", A, null);
        check(h.parseInput("u") == Player.UNDO && h.parseInput("R") == Player.REDO
                && h.parseInput("q") == Player.QUIT, "parseCommands");
    }

    private static void testParseBadInput() {
        HumanPlayer h = new HumanPlayer("Test", A, null);
        check(h.parseInput("abc") == HumanPlayer.INVALID && h.parseInput("0") == HumanPlayer.INVALID
                        && h.parseInput("8") == HumanPlayer.INVALID && h.parseInput("") == HumanPlayer.INVALID
                        && h.parseInput(null) == HumanPlayer.INVALID && h.parseInput("2.5") == HumanPlayer.INVALID,
                "parseBadInput");
    }

    private static void testComputerTakesWin() {
        Board b = new Board();
        b.push(0, N); b.push(1, N); b.push(2, N);      // N N N _ → column 3 wins
        ComputerPlayer cpu = new ComputerPlayer(N, A, new Random(42));
        check(cpu.chooseColumn(b) == 3, "computerTakesWin");
    }

    private static void testComputerBlocks() {
        Board b = new Board();
        for (int i = 0; i < 3; i++) b.push(5, A);      // Arie threatens column 5
        ComputerPlayer cpu = new ComputerPlayer(N, A, new Random(42));
        check(cpu.chooseColumn(b) == 5, "computerBlocks");
    }

    private static void testComputerPrefersWinOverBlock() {
        Board b = new Board();
        for (int i = 0; i < 3; i++) b.push(0, A);      // Arie threatens column 0
        for (int i = 0; i < 3; i++) b.push(6, N);      // Nithya can win in column 6
        ComputerPlayer cpu = new ComputerPlayer(N, A, new Random(42));
        check(cpu.chooseColumn(b) == 6, "computerPrefersWinOverBlock");
    }

    private static void testComputerNeverPicksFullColumn() {
        Board b = new Board();
        for (int col = 0; col < Board.COLS; col++) {
            if (col == 4) continue;                     // leave only column 4 open
            for (int row = 0; row < Board.ROWS; row++) b.push(col, (row % 2 == 0) ? A : N);
        }
        ComputerPlayer cpu = new ComputerPlayer(N, A, new Random(42));
        boolean ok = true;
        for (int i = 0; i < 20; i++) {
            if (cpu.chooseColumn(b) != 4) ok = false;
        }
        check(ok && cpu.chooseColumn(fullBoard()) == -1, "computerNeverPicksFullColumn");
    }

    private static void testComputerLeavesBoardUnchanged() {
        Board b = new Board();
        b.push(0, A); b.push(3, N);
        String before = b.toString();
        new ComputerPlayer(N, A, new Random(42)).chooseColumn(b);
        check(b.toString().equals(before), "computerLeavesBoardUnchanged");
    }
}
