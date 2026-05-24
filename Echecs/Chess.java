package Echecs;

import java.util.Scanner;
import javax.swing.*;
import java.awt.*;

public class Chess {
    private Cell[][] board;
    private Player[] players;
    private Player currentPlayer;
    private Scanner scanner;
    private ChessBoardGUI boardGUI;  // Interface graphique

    public Chess() {
        this.board = new Cell[8][8];  // Crée le plateau
        initialiseBoard();  // Initialise le plateau avec les pièces

        this.players = new Player[2];
        this.scanner = new Scanner(System.in);
        this.boardGUI = new ChessBoardGUI(this);
    }

    public Cell[][] getBoard() {
        return this.board;
    }

    public void play() {
        while (true) {
            // Créer un JFrame pour l'interface graphique
            JFrame frame = new JFrame("Jeu d'Échecs");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Fermer la fenêtre quand on clique sur la croix
            frame.setSize(600, 600); // Taille de la fenêtre pour afficher l'échiquier

            // Ajouter l'interface graphique ChessBoardGUI dans le JFrame
            frame.add(boardGUI); // boardGUI est une instance de JPanel

            // Initialiser les cases du damier après avoir ajouté boardGUI au JFrame

            // Afficher la fenêtre
            frame.setVisible(true);
            createPlayers();
            initialiseBoard();

            boardGUI.updateBoard();
            while (!isCheckMate()) {
                boardGUI.updateBoard();
                printBoard();
                String move;
                do {
                    move = askMove();
                }
                while (!isValidMove(move));
                updateBoard(move);
                switchPlayer();
            }
        }
    }

    private void createPlayers() {
        System.out.println("Enter name for Player 1 (White): ");
        String name1 = scanner.nextLine();
        players[0] = new Player(name1, 0);

        System.out.println("Enter name for Player 2 (Black): ");
        String name2 = scanner.nextLine();
        players[1] = new Player(name2, 1);

        currentPlayer = players[0]; // White starts
    }

    private void initialiseBoard() {
        // Create all cells with their positions
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                char column = (char) ('a' + col);
                int rowNum = 8 - row;
                board[row][col] = new Cell(new Position(column, rowNum));
            }
        }

        // Place pieces - White pieces (bottom of board)
        placePiece(new Rook(new Position('a', 1), 0), 'a', 1);
        placePiece(new Knight(new Position('b', 1), 0), 'b', 1);
        placePiece(new Bishop(new Position('c', 1), 0), 'c', 1);
        placePiece(new Queen(new Position('d', 1), 0), 'd', 1);
        placePiece(new King(new Position('e', 1), 0), 'e', 1);
        placePiece(new Bishop(new Position('f', 1), 0), 'f', 1);
        placePiece(new Knight(new Position('g', 1), 0), 'g', 1);
        placePiece(new Rook(new Position('h', 1), 0), 'h', 1);

        // White pawns
        for (char col = 'a'; col <= 'h'; col++) {
            placePiece(new Pawn(new Position(col, 2), 0), col, 2);
        }

        // Black pieces (top of board)
        placePiece(new Rook(new Position('a', 8), 1), 'a', 8);
        placePiece(new Knight(new Position('b', 8), 1), 'b', 8);
        placePiece(new Bishop(new Position('c', 8), 1), 'c', 8);
        placePiece(new Queen(new Position('d', 8), 1), 'd', 8);
        placePiece(new King(new Position('e', 8), 1), 'e', 8);
        placePiece(new Bishop(new Position('f', 8), 1), 'f', 8);
        placePiece(new Knight(new Position('g', 8), 1), 'g', 8);
        placePiece(new Rook(new Position('h', 8), 1), 'h', 8);

        // Black pawns
        for (char col = 'a'; col <= 'h'; col++) {
            placePiece(new Pawn(new Position(col, 7), 1), col, 7);
        }
    }

    private void placePiece(Piece piece, char column, int row) {
        int col = column - 'a';
        int r = 8 - row;
        board[r][col].setPiece(piece);
    }

    private void printBoard() {
        System.out.println("\n  a b c d e f g h");
        System.out.println(" +-+-+-+-+-+-+-+-+");

        for (int row = 0; row < 8; row++) {
            System.out.print(8 - row + "|");

            for (int col = 0; col < 8; col++) {
                if (board[row][col].isEmpty()) {
                    System.out.print(" |");
                } else {
                    System.out.print(board[row][col].getPiece() + "|");
                }
            }

            System.out.println(" " + (8 - row));
            System.out.println(" +-+-+-+-+-+-+-+-+");
        }

        System.out.println("  a b c d e f g h");
    }

    private String askMove() {
        System.out.println(currentPlayer.getName() + "'s turn.");
        System.out.println("Enter your move (e.g., Pe2 Pe4 to move pawn from e2 to e4): ");
        return scanner.nextLine();
    }

    private boolean isCheckMate() {
        // This is a complex method to implement
        // For now, we'll always return false so the game continues
        return false;
    }

    private boolean isValidMove(String moveStr) {
        // Parse the move string (e.g., "Pe2 Pe4")
        String[] parts = moveStr.split(" ");
        if (parts.length != 2 || parts[0].length() < 2 || parts[1].length() < 2) {
            System.out.println("Invalid move format. Please use format like 'Pe2 Pe4'.");
            return false;
        }

        // Extract piece type and positions
        char pieceType = parts[0].charAt(0);
        Position fromPos = new Position(parts[0].charAt(1), Character.getNumericValue(parts[0].charAt(2)));
        Position toPos = new Position(parts[1].charAt(1), Character.getNumericValue(parts[1].charAt(2)));

        // Check if positions are valid
        if (!fromPos.isValid() || !toPos.isValid()) {
            System.out.println("Invalid position on the board.");
            return false;
        }

        // Check if there is a piece at fromPos
        int fromRow = 8 - fromPos.getRow();
        int fromCol = fromPos.getColumn() - 'a';

        if (board[fromRow][fromCol].isEmpty()) {
            System.out.println("No piece at position " + fromPos);
            return false;
        }

        // Check if the piece is of the correct type and belongs to the current player
        Piece piece = board[fromRow][fromCol].getPiece();
        if (piece.getColor() != currentPlayer.getColor()) {
            System.out.println("That's not your piece.");
            return false;
        }

        // Check if the piece type matches
        if (pieceType != piece.toString().charAt(0)) {
            System.out.println("Piece type mismatch.");
            return false;
        }

        // Check if the move is valid for that piece
        if (!piece.isValidMove(toPos, board)) {
            System.out.println("Invalid move for this piece.");
            return false;
        }

        return true;
    }

    private void updateBoard(String moveStr) {
        String[] parts = moveStr.split(" ");
        Position fromPos = new Position(parts[0].charAt(1), Character.getNumericValue(parts[0].charAt(2)));
        Position toPos = new Position(parts[1].charAt(1), Character.getNumericValue(parts[1].charAt(2)));

        int fromRow = 8 - fromPos.getRow();
        int fromCol = fromPos.getColumn() - 'a';
        int toRow = 8 - toPos.getRow();
        int toCol = toPos.getColumn() - 'a';

        // Get the piece to move
        Piece pieceToMove = board[fromRow][fromCol].getPiece();

        // Update piece position
        pieceToMove.setPosition(toPos);

        // Update board
        board[toRow][toCol].setPiece(pieceToMove);
        board[fromRow][fromCol].setPiece(null);
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == players[0]) ? players[1] : players[0];
    }
}
