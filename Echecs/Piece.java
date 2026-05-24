package Echecs;

public interface Piece {
    boolean isValidMove(Position newPosition, Cell[][] board);
    Position getPosition();
    void setPosition(Position position);
    int getColor();
}
