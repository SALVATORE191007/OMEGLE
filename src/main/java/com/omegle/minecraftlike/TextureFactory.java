package com.omegle.minecraftlike;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.EnumMap;
import java.util.Map;
import java.util.Random;

public class TextureFactory {
    private static final int TEXTURE_SIZE = 16;
    private final Map<BlockType, BufferedImage> cache = new EnumMap<>(BlockType.class);
    private final Random random = new Random(42);

    public BufferedImage textureFor(BlockType type) {
        return cache.computeIfAbsent(type, this::generateTexture);
    }

    private BufferedImage generateTexture(BlockType type) {
        BufferedImage image = new BufferedImage(TEXTURE_SIZE, TEXTURE_SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setColor(type.getPrimary());
        g2d.fillRect(0, 0, TEXTURE_SIZE, TEXTURE_SIZE);

        g2d.setColor(type.getSecondary());
        for (int i = 0; i < 30; i++) {
            int x = random.nextInt(TEXTURE_SIZE);
            int y = random.nextInt(TEXTURE_SIZE);
            g2d.fillRect(x, y, 2, 2);
        }

        if (type == BlockType.GRASS) {
            g2d.setColor(new Color(62, 123, 40));
            g2d.fillRect(0, 0, TEXTURE_SIZE, 4);
        }

        g2d.dispose();
        return image;
    }
}
