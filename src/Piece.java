public abstract class Piece {
    private int pieceValue;
    private String symbol;
    private boolean isFirstMove;
    private boolean isWhite;

    public Piece() {
        pieceValue = 0;
        symbol = "";
        isFirstMove = true;
        isWhite = true;
    }

    public Piece(int pieceValue, String symbol, boolean isFirstMove, boolean isWhite) {
        this.pieceValue = pieceValue;
        this.symbol = symbol;
        this.isFirstMove = isFirstMove;
        this.isWhite = isWhite;
    }

    public int getPieceValue() {
        return pieceValue;
    }

    public void setPieceValue(int pieceValue) {
        this.pieceValue = pieceValue;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public boolean isFirstMove() {
        return isFirstMove;
    }

    public void setFirstMove(boolean firstMove) {
        isFirstMove = firstMove;
    }

    public boolean isWhite() {
        return isWhite;
    }

    public void setWhite(boolean white) {
        isWhite = white;
    }

    public abstract Piece move();
    public abstract boolean isMoveValid();

}
