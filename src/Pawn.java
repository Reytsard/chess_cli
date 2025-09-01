public class Pawn extends Piece{

    public Pawn(){
        this.setWhite(false);
    }
    public Pawn(boolean isWhite){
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
