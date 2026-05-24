package Echecs;

public abstract class AbstractPiece implements Piece {
    protected Position position;
    protected int color; // 0 for white, 1 for black

    public AbstractPiece(Position position, int color) {
        this.position = position;
        this.color = color;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public void setPosition(Position position) {
        this.position = position;
    }

    @Override
    public int getColor() {
        return color;
    }

    // Helper methods for piece movement validation
    protected boolean isDestinationOccupiedByAlly(Position newPosition, Cell[][] board) {
        int col = newPosition.getColumn() - 'a';
        int row = 8 - newPosition.getRow();

        if (!board[row][col].isEmpty()) {
            return board[row][col].getPiece().getColor() == this.color;
        }
        return false;
    }

    // Check if the path to destination is clear (for pieces that move in straight lines)
    protected boolean isPathClear(Position newPosition, Cell[][] board) {
        int startCol = position.getColumn() - 'a';
        int startRow = 8 - position.getRow();
        int endCol = newPosition.getColumn() - 'a';
        int endRow = 8 - newPosition.getRow();

        int rowStep = Integer.compare(endRow, startRow);
        int colStep = Integer.compare(endCol, startCol);

        int currentRow = startRow + rowStep;
        int currentCol = startCol + colStep;

        while (currentRow != endRow || currentCol != endCol) {
            if (!board[currentRow][currentCol].isEmpty()) {
                return false;
            }
            currentRow += rowStep;
            currentCol += colStep;
        }

        return true;
    }
}
