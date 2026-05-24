package Echecs;

public class Player {
    private String name;
    private int color; // 0 for white, 1 for black

    public Player(String name, int color) {
        this.name = name;
        this.color = color;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getColor() {
        return color;
    }

    public void setColor(int color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return name + " (" + (color == 0 ? "white" : "black") + ")";
    }
}