public class Rook extends Piece{

    public Rook(boolean isWhite){
        this.setWhite(isWhite);
    }
    @Override
    public Piece move() {
        return null;
    }

    @Override
    public boolean isMoveValid() {
        return false;
    }
}
