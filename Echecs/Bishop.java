package Echecs;

public class Bishop extends AbstractPiece {

    public Bishop(Position position, int color) {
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

        // Bishop can only move diagonally (same difference in row and column)
        boolean isDiagonal = rowDiff == colDiff && rowDiff > 0;

        return isDiagonal && isPathClear(newPosition, board);
    }

    @Override
    public String toString() {
        return color == 0 ? "B" : "b";
    }
}
