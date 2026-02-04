package com.omegle.minecraftlike;

import java.awt.Color;

public enum BlockType {
    GRASS("Pasto", new Color(95, 159, 53), new Color(110, 76, 42)),
    DIRT("Tierra", new Color(133, 94, 66), new Color(110, 76, 42)),
    STONE("Piedra", new Color(125, 125, 125), new Color(95, 95, 95)),
    WATER("Agua", new Color(64, 118, 196), new Color(51, 94, 168));

    private final String displayName;
    private final Color primary;
    private final Color secondary;

    BlockType(String displayName, Color primary, Color secondary) {
        this.displayName = displayName;
        this.primary = primary;
        this.secondary = secondary;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Color getPrimary() {
        return primary;
    }

    public Color getSecondary() {
        return secondary;
    }
}
