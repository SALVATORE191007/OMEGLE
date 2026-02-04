package com.omegle.minecraftlike;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

public class GamePanel extends JPanel {
    private static final int GRID_SIZE = 16;
    private static final int CELL_SIZE = 32;

    private final BlockType[][] blocks = new BlockType[GRID_SIZE][GRID_SIZE];
    private final TextureFactory textureFactory = new TextureFactory();
    private BlockType selectedBlock = BlockType.GRASS;

    public GamePanel() {
        setPreferredSize(new Dimension(GRID_SIZE * CELL_SIZE, GRID_SIZE * CELL_SIZE));
        initializeWorld();
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent event) {
                handleClick(event);
            }
        });
    }

    public void setSelectedBlock(BlockType selectedBlock) {
        this.selectedBlock = selectedBlock;
    }

    private void initializeWorld() {
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {
                blocks[row][col] = BlockType.GRASS;
            }
        }
    }

    private void handleClick(MouseEvent event) {
        Point cell = cellFor(event.getX(), event.getY());
        if (cell == null) {
            return;
        }
        if (event.getButton() == MouseEvent.BUTTON1) {
            blocks[cell.y][cell.x] = selectedBlock;
        } else if (event.getButton() == MouseEvent.BUTTON3) {
            blocks[cell.y][cell.x] = BlockType.DIRT;
        }
        repaint();
    }

    private Point cellFor(int x, int y) {
        int col = x / CELL_SIZE;
        int row = y / CELL_SIZE;
        if (col < 0 || col >= GRID_SIZE || row < 0 || row >= GRID_SIZE) {
            return null;
        }
        return new Point(col, row);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g2d = (Graphics2D) graphics;
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);

        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {
                BufferedImage texture = textureFactory.textureFor(blocks[row][col]);
                g2d.drawImage(texture, col * CELL_SIZE, row * CELL_SIZE, CELL_SIZE, CELL_SIZE, null);
            }
        }
    }
}
