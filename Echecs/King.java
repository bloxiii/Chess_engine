package Echecs;

public class King extends AbstractPiece {

    public King(Position position, int color) {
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

        // King can move one square in any direction
        int rowDiff = Math.abs(position.getRow() - newPosition.getRow());
        int colDiff = Math.abs(position.getColumn() - newPosition.getColumn());

        return rowDiff <= 1 && colDiff <= 1 && (rowDiff != 0 || colDiff != 0);
    }

    @Override
    public String toString() {
        return color == 0 ? "K" : "k";
    }
}
