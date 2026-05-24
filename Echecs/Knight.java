package Echecs;

public class Knight extends AbstractPiece {

    public Knight(Position position, int color) {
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

        // Knight moves in an L shape: 2 squares in one direction and 1 in the perpendicular direction
        return (rowDiff == 2 && colDiff == 1) || (rowDiff == 1 && colDiff == 2);
    }

    @Override
    public String toString() {
        return color == 0 ? "N" : "n";
    }
}
