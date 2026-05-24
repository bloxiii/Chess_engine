package Echecs;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.io.File;

public class ChessBoardGUI extends JPanel {
    private final Chess chessGame;
    private final JButton[][] buttons = new JButton[8][8];

    public ChessBoardGUI(Chess chessGame) {
        this.chessGame = chessGame;
        this.setLayout(new GridLayout(8, 8));
        initializeBoard();
    }

    private void initializeBoard() {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                buttons[row][col] = new JButton();
                buttons[row][col].setFont(new Font("Arial", Font.PLAIN, 20));
                buttons[row][col].setEnabled(false);
                buttons[row][col].setBackground((row + col) % 2 == 0 ? Color.red : Color.green);
                this.add(buttons[row][col]);

            }
        }

    }

    public void updateBoard() {
        // Vérification de l'initialisation du plateau
        if (chessGame.getBoard() == null) {
            System.out.println("Le plateau est toujours null.");
            return;
        }

        // Chemin vers le dossier où se trouvent les images
        String imagePath = "/images/";

        // Mise à jour de chaque case avec l'image correspondante
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = chessGame.getBoard()[row][col].getPiece();

                // Remplacer le texte par une image de la pièce
                if (piece != null) {

                    String pieceImage = getPieceImage(piece);
                    String imagePath1 = "C:/Users/enzol/IdeaProjects/ProjetJava/resources/images/" + pieceImage;
                    File imageFile = new File(imagePath1);
                    ImageIcon icon = new ImageIcon(imageFile.getAbsolutePath());
                    Image image = icon.getImage(); // Obtenir l'image
                    Image resizedImage = image.getScaledInstance(50, 50, Image.SCALE_SMOOTH); // Redimensionner l'image



                    buttons[row][col].setIcon(new ImageIcon(resizedImage));
                } else {
                    buttons[row][col].setIcon(null); // Case vide
                }
            }
        }

        // Forcer la mise à jour de la mise en page et du dessin après chaque modification
        revalidate(); // Recalcule la mise en page du panel
        repaint();    // Redessine le panel
    }

    // Méthode pour obtenir l'image correspondante à chaque pièce
    private String getPieceImage(Piece piece) {
        // Selon la pièce et sa couleur, retourne le nom du fichier image
        if (piece instanceof King) {
            return piece.getColor() == 0 ? "king_white.png.png" : "king_black.png.png";
        } else if (piece instanceof Queen) {
            return piece.getColor() == 0 ? "queen_white.png.png" : "queen_black.png.png";
        } else if (piece instanceof Rook) {
            return piece.getColor() == 0 ? "rook_white.png.png" : "rook_black.png.png";
        } else if (piece instanceof Bishop) {
            return piece.getColor() == 0 ? "bishop_white.png.png" : "bishop_black.png.png";
        } else if (piece instanceof Knight) {
            return piece.getColor() == 0 ? "pawn_white.png.png" : "pawn_black.png.png";
        } else if (piece instanceof Pawn) {
            return piece.getColor() == 0 ? "pawn_white.png.png" : "pawn_black.png.png";
        }
        return null;
    }

}
