package Echecs;

public class Cell {
    private final Position position;
    private boolean isEmpty;
    private Piece piece; // Using the Piece interface to store any type of piece

    public Cell(Position position) {
        this.position = position;
        this.isEmpty = true;
        this.piece = null;
    }

    // Getters and setters
    public Position getPosition() {
        return position;
    }

    public boolean isEmpty() {
        return isEmpty;
    }

    public void setEmpty(boolean isEmpty) {
        this.isEmpty = isEmpty;
    }

    public Piece getPiece() {
        return piece;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
        this.isEmpty = (piece == null);
    }

    @Override
    public String toString() {
        if (isEmpty) {
            return " ";
        } else {
            return piece.toString();
        }
    }
}
