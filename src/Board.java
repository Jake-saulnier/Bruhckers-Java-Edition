import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;

import javafx.scene.image.*;

public class Board {
    private final Piece[][] board = new Piece[8][8];

    public void setPiece(int row, int col, Piece piece) {
        this.board[row][col] = piece;
    }
    public Piece getPiece(int row, int col) { return board[row][col]; }
    

    public void populateBoard() {
    	for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 8; col++) {
                if ((col + row) % 2 == 1) {
                    int [] position = {col*100, row*100};
                    setPiece(row, col, new Piece(Color.GREEN, position));
                }
            }
        }
        for (int row = 5; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if ((col + row)  % 2 == 1) {
                	int [] position = {col*100, row*100};
                    setPiece(row, col, new Piece(Color.RED, position));
                }
            }
        }
    }
    
    public void drawBoard(BorderPane root) {
    	populateBoard();
    	GridPane grid = new GridPane();
    	int tileSize = 100;
    	int boardSize = 8;	
    	
    	for (int col = 0; col < boardSize; col ++){
		    for (int row = 0; row < boardSize; row ++) {
		    	
		    	StackPane cell = new StackPane();
		    	
		    	Rectangle square = new Rectangle(tileSize, tileSize);		    					
		    	square.setFill((row + col) % 2 == 0 ? Color.WHITE : Color.BLACK);
		    	cell.getChildren().add(square);
		    	
		    	if (board[row][col] != null) {
		    		ImageView piece = new ImageView(board[row][col].getImage());
		    		piece.setFitHeight(tileSize * 0.8);
		    		piece.setFitWidth(tileSize * 0.8);
		    		cell.getChildren().add(piece);
		    	}
		    	grid.add(cell, col, row);
		    }			    
		}
    	
    	root.getChildren().add(grid);
    }
}
