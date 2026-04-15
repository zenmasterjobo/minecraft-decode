package adventure;

/**
 * Types of armor in Minecraft. Chest, leggings, and armor tint colors match
 * each tier (Steve shirt / jeans when {@link #NONE}).
 */
public enum ArmorType {

    NONE(0),
    LEATHER(4),
    CHAINMAIL(10),
    IRON(12),
    GOLD(8),
    DIAMOND(16),
    NETHERITE(20);

    private final int protectionPoints;

    ArmorType(int protectionPoints) {
        this.protectionPoints = protectionPoints;
    }

    public int getProtectionPoints() {
        return protectionPoints;
    }

    /** Shirt if no armor, otherwise chestplate color for this tier. */
    public String chestplateColor() {
        return switch (this) {
            case NONE -> "#00AAAA"; // Steve's cyan shirt
            case LEATHER -> "#A06540";
            case CHAINMAIL -> "#9A9A9A";
            case IRON -> "#D8D8D8";
            case GOLD -> "#FFE947";
            case DIAMOND -> "#3AB3DA";
            case NETHERITE -> "#3C2A32";
        };
    }

    /** Pants if no armor, otherwise leggings color for this tier. */
    public String leggingsColor() {
        return switch (this) {
            case NONE -> "#2B2B9B"; // Steve's blue pants
            case LEATHER -> "#6E4428";
            case CHAINMAIL -> "#6E6E6E";
            case IRON -> "#A8A8A8";
            case GOLD -> "#C9A227";
            case DIAMOND -> "#2596B8";
            case NETHERITE -> "#281C22";
        };
    }

    /** Slightly different shade for the pixel-armor cells on the sprite. */
    public String armorSpriteTint() {
        return switch (this) {
            case NONE -> "#000000"; // unused when drawing shirt
            case LEATHER -> "#C6813E";
            case CHAINMAIL -> "#8A8A8A";
            case IRON -> "#C8C8C8";
            case GOLD -> "#F0D040";
            case DIAMOND -> "#4EC9E0";
            case NETHERITE -> "#4A3848";
        };
    }
}
