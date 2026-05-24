package Echecs;

import java.net.URL;
import java.io.File;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Test d'affichage d'image");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setLocationRelativeTo(null);  // Centre la fenêtre à l'écran

        ImageIcon icone = new ImageIcon("C:/Users/enzol/IdeaProjects/ProjetJava/resources/images/pawn_black.png.png");

        JLabel image = new JLabel(icone);
        frame.add(image);
        frame.setVisible(true);

        // Charge une image à partir d'un chemin absolu
            // Crée une instance de Chess pour initialiser les composants du jeu
            Chess chessGame = new Chess();


            // Crée la fenêtre principale (JFrame)


            // Crée l'interface graphique du plateau d'échecs et la place dans le JFrame
            chessGame.play();
        };
    }
