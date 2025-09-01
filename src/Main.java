public class Main {
    public static void main(String[] args) {
        Main program;
        try {
            program = new Main();
            program.run();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public void run() {
        ChessBoard board = new ChessBoard(createBoard());
        while(!board.hasWinner()){

        }
    }

    ChessBoardSquare[][] createBoard() {
        ChessBoardSquare[][] newBoard = new ChessBoardSquare[8][8];
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                newBoard[i][j] = new ChessBoardSquare(i, j, null);
            }
        }

        setUpPiecesOnBoard(newBoard);
        return newBoard;

    }

    private ChessBoardSquare[][] setUpPiecesOnBoard(ChessBoardSquare[][] newBoard) {
        for (int i = 0; i < 8; i++) {
            newBoard[i][1].setPiece(new Pawn(true));
            newBoard[i][6].setPiece(new Pawn(false));
        }

        //white pieces
        newBoard[0][0].setPiece(new Rook(true));
        newBoard[7][0].setPiece(new Rook(true));

        newBoard[1][0].setPiece(new Knight(true));
        newBoard[6][0].setPiece(new Knight(true));

        newBoard[2][0].setPiece(new Bishop(true));
        newBoard[5][0].setPiece(new Bishop(true));

        newBoard[3][0].setPiece(new Queen(true));
        newBoard[4][0].setPiece(new King(true));

        //black pieces
        newBoard[0][7].setPiece(new Rook(true));
        newBoard[7][7].setPiece(new Rook(true));

        newBoard[1][7].setPiece(new Knight(true));
        newBoard[6][7].setPiece(new Knight(true));

        newBoard[2][7].setPiece(new Bishop(true));
        newBoard[5][7].setPiece(new Bishop(true));

        newBoard[3][7].setPiece(new Queen(true));
        newBoard[4][7].setPiece(new King(true));


        return newBoard;
    }

}
