public class Board {
    private final Piece[][] board = new Piece[8][8];

    public void setPiece(int row, int col, Piece piece) {
        this.board[row][col] = piece;
    }
    public Piece getPiece(int row, int col) { return board[row][col]; }

    public void drawBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 8; col++) {
                if (col % 2 == 1) {
                    int [] position = {row, col};
                    setPiece(row, col, new Piece(Piece.Colour.GREEN, position));
                }
            }
        }
        for (int row = 5; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (col % 2 == 0) {
                    int [] position = {row, col};
                    setPiece(row, col, new Piece(Piece.Colour.RED, position));
                }
            }
        }
    }
}
