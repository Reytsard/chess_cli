public class ChessBoard {
    private boolean hasWinner;
    private ChessBoardSquare[][] board;
    private int turnNumber;
    private boolean isWhiteTurn;

    public ChessBoard() {
        board  = new ChessBoardSquare[8][8];
        hasWinner = false;
        turnNumber = 1;
        isWhiteTurn = true;
    }

    public ChessBoard(ChessBoardSquare[][] board) {
        hasWinner = false;
        turnNumber = 1;
        this.board = board;
        isWhiteTurn = true;
    }

    public boolean hasWinner() {
        return hasWinner;
    }

    public void setHasWinner(boolean hasWinner) {
        this.hasWinner = hasWinner;
    }

    public ChessBoardSquare[][] getBoard() {
        return board;
    }

    public void setBoard(ChessBoardSquare[][] board) {
        this.board = board;
    }

    public int getTurnNumber() {
        return turnNumber;
    }

    public void setTurnNumber(int turnNumber) {
        this.turnNumber = turnNumber;
    }

    public boolean isWhiteTurn() {
        return isWhiteTurn;
    }

    public void setWhiteTurn(boolean whiteTurn) {
        isWhiteTurn = whiteTurn;
    }

    public void nextTurn(){
        isWhiteTurn = !isWhiteTurn;
        if(isWhiteTurn){
            turnNumber++;
        }
    }




}
