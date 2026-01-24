public class Board {
    private final Piece[][] board = new Piece[8][8];

    public void setPiece(int row, int col, Piece piece) {
        board[row][col] = piece;
    }
    public Piece getPiece(int row, int col) {
        return board[row][col];
    }

    public void drawBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 8; col++) {
                if (col % 2 == 1) {
                    setPiece(row, col, new Piece(Piece.Colour.GREEN));
                }
            }
        }
        for (int row = 5; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (col % 2 == 0) {
                    setPiece(row, col, new Piece(Piece.Colour.RED));
                }
            }
        }
    }
}
