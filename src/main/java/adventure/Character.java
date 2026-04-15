package adventure;

/**
 * Represents a Minecraft character with appearance and stats.
 *
 * Skin tone is 1 (lightest) through 6 (darkest). Eye color uses {@link BasicColor}.
 * Torso and leg colors come from {@link ArmorType} (Steve defaults when no armor).
 */
public class Character {

    private static final String[] SKIN_TONE_HEX = {
        "#F5DCC8", // 1 — light
        "#E8C4A8", // 2
        "#D4A574", // 3
        "#C4915E", // 4
        "#8D5524", // 5
        "#5C3618"  // 6 — dark
    };

    private String name;
    private int health;
    private ArmorType armorType;
    private int skinTone;
    private BasicColor eyeColor;
    private boolean hasSword;

    public Character(String name, int health, ArmorType armorType,
                     int skinTone, BasicColor eyeColor, boolean hasSword) {
        this.name = name;
        this.health = health;
        this.armorType = armorType;
        this.skinTone = clampSkinTone(skinTone);
        this.eyeColor = eyeColor;
        this.hasSword = hasSword;
    }

    private static int clampSkinTone(int tone) {
        if (tone < 1) {
            return 1;
        }
        if (tone > 6) {
            return 6;
        }
        return tone;
    }

    public int getArmorProtection() {
        return armorType.getProtectionPoints();
    }

    public String getSkinColorHex() {
        return SKIN_TONE_HEX[skinTone - 1];
    }

    public String getTorsoColorHex() {
        return armorType.chestplateColor();
    }

    public String getLeggingsColorHex() {
        return armorType.leggingsColor();
    }

    /** Color for armor pixels in the mini sprite (see {@link ArmorType#armorSpriteTint()}). */
    public String getArmorTintHex() {
        return armorType.armorSpriteTint();
    }

    public String getEyeColorHex() {
        return eyeColor.getHex();
    }

    public String getTorsoDescription() {
        if (armorType == ArmorType.NONE) {
            return "Shirt (no armor)";
        }
        if (armorType == ArmorType.LEATHER) {
            return "Leather chestplate";
        }
        return armorType.name().charAt(0) + armorType.name().substring(1).toLowerCase()
            + " chestplate";
    }

    public String getLegsDescription() {
        if (armorType == ArmorType.NONE) {
            return "Pants (no armor)";
        }
        if (armorType == ArmorType.LEATHER) {
            return "Leather leggings";
        }
        return armorType.name().charAt(0) + armorType.name().substring(1).toLowerCase()
            + " leggings";
    }

    @Override
    public String toString() {
        String sword = hasSword ? "Yes" : "No";
        return "=== " + name + " ===\n"
             + "Health:     " + health + " / 20\n"
             + "Armor:      " + armorType.name().toLowerCase()
             + " (Protection: " + getArmorProtection() + ")\n"
             + "Skin tone:  " + skinTone + " / 6\n"
             + "Eyes:       " + eyeColor.name() + " (" + getEyeColorHex() + ")\n"
             + "Torso:      " + getTorsoDescription() + " -> " + getTorsoColorHex() + "\n"
             + "Legs:       " + getLegsDescription() + " -> " + getLeggingsColorHex() + "\n"
             + "Has sword:  " + sword;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public ArmorType getArmorType() {
        return armorType;
    }

    public int getSkinTone() {
        return skinTone;
    }

    public BasicColor getEyeColor() {
        return eyeColor;
    }

    public boolean getHasSword() {
        return hasSword;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setArmorType(ArmorType armorType) {
        this.armorType = armorType;
    }

    public void setSkinTone(int skinTone) {
        this.skinTone = clampSkinTone(skinTone);
    }

    public void setEyeColor(BasicColor eyeColor) {
        this.eyeColor = eyeColor;
    }

    public void setHasSword(boolean hasSword) {
        this.hasSword = hasSword;
    }
}
