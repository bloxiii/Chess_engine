package Echecs;

public class Queen extends AbstractPiece {

    public Queen(Position position, int color) {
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

        int startRow = position.getRow();
        int startCol = position.getColumn();
        int endRow = newPosition.getRow();
        int endCol = newPosition.getColumn();

        int rowDiff = Math.abs(startRow - endRow);
        int colDiff = Math.abs(startCol - endCol);

        // Queen can move like a rook (horizontally or vertically)
        // or like a bishop (diagonally)
        boolean validDirection = (rowDiff == 0 && colDiff > 0) || // horizontal
                (colDiff == 0 && rowDiff > 0) || // vertical
                (rowDiff == colDiff && rowDiff > 0); // diagonal

        return validDirection && isPathClear(newPosition, board);
    }

    @Override
    public String toString() {
        return color == 0 ? "Q" : "q";
    }
}
