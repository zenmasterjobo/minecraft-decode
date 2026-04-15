package adventure;

/**
 * A simple character you describe with a name, health, and whether they carry a sword.
 * (Later lessons add armor, skin, eyes, and an HTML character sheet.)
 */
public class Character {

    private String name;
    private int health;
    private boolean hasSword;

    public Character(String name, int health, boolean hasSword) {
        this.name = name;
        this.health = health;
        this.hasSword = hasSword;
    }

    @Override
    public String toString() {
        String sword = hasSword ? "Yes" : "No";
        return "=== " + name + " ===\n"
             + "Health:    " + health + " / 20\n"
             + "Has sword: " + sword;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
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

    public void setHasSword(boolean hasSword) {
        this.hasSword = hasSword;
    }
}
