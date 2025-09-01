public class Knight extends Piece{

    public Knight(boolean isWhite){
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
