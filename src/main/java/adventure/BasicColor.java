package adventure;

/**
 * Named colors for your character's eyes.
 * Each name maps to one hex color — you pick the name in code, not the hex.
 */
public enum BasicColor {

    RED("#FF5555"),
    ORANGE("#FFAA00"),
    YELLOW("#FFFF55"),
    LIME("#55FF55"),
    GREEN("#00AA00"),
    CYAN("#55FFFF"),
    LIGHT_BLUE("#55AAFF"),
    BLUE("#5555FF"),
    PURPLE("#AA00AA"),
    MAGENTA("#FF55FF"),
    PINK("#FF69B4"),
    BROWN("#8B4513"),
    BLACK("#222222"),
    GRAY("#555555"),
    LIGHT_GRAY("#AAAAAA"),
    WHITE("#FFFFFF");

    private final String hex;

    BasicColor(String hex) {
        this.hex = hex;
    }

    /** The HTML/CSS hex color, always starting with # */
    public String getHex() {
        return hex;
    }
}
