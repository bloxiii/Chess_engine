package Echecs;

public class Position {
    private char column;
    private int row;

    public Position(char column, int row) {
        this.column = column;
        this.row = row;
    }

    // Getters and setters
    public char getColumn() {
        return column;
    }

    public void setColumn(char column) {
        this.column = column;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    @Override
    public String toString() {
        return "" + column + row;
    }

    // Utility method to check if a position is valid on the board
    public boolean isValid() {
        return column >= 'a' && column <= 'h' && row >= 1 && row <= 8;
    }
}
