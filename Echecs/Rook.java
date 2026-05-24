package Echecs;

public class Rook extends AbstractPiece {

    public Rook(Position position, int color) {
        super(position, color);
    }

    @Override
    public boolean isValidMove(Position newPosition, Cell[][] board) {
        if (!newPosition.isValid()) {
            return false;
        }

        // Check if destination is occupied by an ally
        if (isDestinationOccupiedByAlly(newPosition, board)) {
            return false;
        }

        int rowDiff = Math.abs(position.getRow() - newPosition.getRow());
        int colDiff = Math.abs(position.getColumn() - newPosition.getColumn());

        // Rook can only move horizontally or vertically
        boolean isHorizontalOrVertical = (rowDiff == 0 && colDiff > 0) || (colDiff == 0 && rowDiff > 0);

        return isHorizontalOrVertical && isPathClear(newPosition, board);
    }

    @Override
    public String toString() {
        return color == 0 ? "R" : "r";
    }
}