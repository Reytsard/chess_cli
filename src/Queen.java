public class Queen extends Piece{

    public Queen(boolean isWhite){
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
