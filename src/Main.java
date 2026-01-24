//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


void main() {
    Board board = new Board();
    board.drawBoard();
    Piece tempPiece;
    for (int row = 0; row < 8; row ++){
        String rowString = "";
        for (int column = 0; column < 8; column ++) {
            tempPiece = board.getPiece(row, column);
            if (tempPiece != null) { rowString += (tempPiece.pieceInfo()) + " "; }
            else { rowString += "EMPTY "; }

        }
        IO.println(rowString);
    };

}
