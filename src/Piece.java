import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class Piece {
    public javafx.scene.paint.Paint colour;
    public boolean isKing = false;
    public int[] position;

    public Piece(javafx.scene.paint.Paint colour, int[] position) {
        this.colour = colour;
        this.position = position;        
    }
    public void crownKing(){
        isKing = true;
    }
    public String pieceInfo() { return (this.colour.toString() + (this.isKing ? " King" : " Peasant")); }
    public int[] getPos() {return this.position;}
    
    public Image getImage() {
    	if (this.colour == Color.GREEN) {
    		Image greenDef = new Image(getClass().getResource("/piecePics/greenDef.png").toExternalForm());
    		return greenDef;
    	} else {
    		Image redDef = new Image(getClass().getResource("/piecePics/redDef.png").toExternalForm());
    		return redDef;
    	}
    }
}