public class Piece {
    public enum Colour {RED, GREEN}
    public Colour colour;
    public boolean isKing = false;

    public Piece(Colour colour) {
        this.colour = colour;
    }
    public void crownKing(){
        isKing = true;
    }
}
