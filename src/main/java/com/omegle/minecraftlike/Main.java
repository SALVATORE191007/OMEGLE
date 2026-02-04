package com.omegle.minecraftlike;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::createAndShowUi);
    }

    private static void createAndShowUi() {
        JFrame frame = new JFrame("Minecraft Java (prototipo 2D)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GamePanel gamePanel = new GamePanel();
        JLabel statusLabel = new JLabel("Selecciona un bloque y haz clic izquierdo para colocar. Clic derecho = tierra.");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        for (BlockType type : BlockType.values()) {
            JButton button = new JButton(type.getDisplayName());
            button.addActionListener(event -> {
                gamePanel.setSelectedBlock(type);
                statusLabel.setText("Bloque seleccionado: " + type.getDisplayName());
            });
            toolbar.add(button);
        }

        frame.add(toolbar, BorderLayout.NORTH);
        frame.add(gamePanel, BorderLayout.CENTER);
        frame.add(statusLabel, BorderLayout.SOUTH);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
