package Echecs;

public class Pawn extends AbstractPiece {

    private boolean hasMoved;

    public Pawn(Position position, int color) {
        super(position, color);
        this.hasMoved = false;
    }

    @Override
    public void setPosition(Position position) {
        super.setPosition(position);
        this.hasMoved = true;
    }

    @Override
    public boolean isValidMove(Position newPosition, Cell[][] board) {
        if (!newPosition.isValid()) {
            return false;
        }

        int direction = (color == 0) ? 1 : -1; // White pawns move up, black pawns move down
        int startRow = position.getRow();
        int startCol = position.getColumn();
        int endRow = newPosition.getRow();
        int endCol = newPosition.getColumn();

        int rowDiff = endRow - startRow;
        int colDiff = Math.abs(endCol - startCol);

        // Forward movement (no capture)
        if (colDiff == 0) {
            // Single square forward
            if (rowDiff == direction) {
                // Destination must be empty
                return board[8 - endRow][endCol - 'a'].isEmpty();
            }
            // Double square forward from starting position
            else if (rowDiff == 2 * direction && !hasMoved) {
                // Both squares must be empty
                boolean midSquareEmpty = board[8 - (startRow + direction)][startCol - 'a'].isEmpty();
                boolean destSquareEmpty = board[8 - endRow][endCol - 'a'].isEmpty();
                return midSquareEmpty && destSquareEmpty;
            }
        }
        // Diagonal capture
        else if (colDiff == 1 && rowDiff == direction) {
            // Destination must contain an opponent's piece
            Cell destCell = board[8 - endRow][endCol - 'a'];
            return !destCell.isEmpty() && destCell.getPiece().getColor() != this.color;
        }

        return false;
    }

    @Override
    public String toString() {
        return color == 0 ? "P" : "p";
    }
}