public class Piece {
    public enum Colour {RED, GREEN}
    public Colour colour;
    public boolean isKing = false;
    public int[] position;

    public Piece(Colour colour, int[] position) {
        this.colour = colour;
        this.position = position;
    }
    public void crownKing(){
        isKing = true;
    }
    public String pieceInfo() { return (this.colour.toString() + (this.isKing ? " King" : " Peasant")); }
    public int[] getPos() {return this.position;}
}
