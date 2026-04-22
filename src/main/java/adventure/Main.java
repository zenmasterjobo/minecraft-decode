package adventure;
import javax.swing.JOptionPane;

/**
 * Entry point — the first thing that runs when you hit Run.
 *
 * <p><strong>Lesson 1:</strong> Practice {@link String}, {@code int}, and {@code boolean}
 * by editing the values passed to {@code new Character(...)}. Output is only in the console.
 */
public class Main {

    enum Biome {
        DESERT, JUNGLE, TUNDRA, SWAMP, MOUNTAINS;

        @Override
        public String toString() {
            String s = name().toLowerCase();
            return Character.toUpperCase(s.charAt(0)) + s.substring(1);
        }
    }

    enum Mob {
        CREEPER, ZOMBIE, ENDERMAN, SKELETON, WITCH;

        @Override
        public String toString() {
            String s = name().toLowerCase();
            return Character.toUpperCase(s.charAt(0)) + s.substring(1);
        }
    }

    enum Tool {
        DIAMOND_SWORD, IRON_PICKAXE, GOLDEN_AXE, WOODEN_SHOVEL, NETHERITE_HOE;

        @Override
        public String toString() {
            return name().replace("_", " ").charAt(0)
                    + name().replace("_", " ").substring(1).toLowerCase();
        }
    }

    public static void main(String[] args) {

        // --- Free text inputs ---
        String playerName = JOptionPane.showInputDialog("Enter a player name:");
        String number     = JOptionPane.showInputDialog("Enter a number:");
        String adjective  = JOptionPane.showInputDialog("Enter an adjective (e.g. smelly, enormous):");
        String food       = JOptionPane.showInputDialog("Enter a food:");

        // --- Enum dropdown inputs ---
        Biome[] biomes = Biome.values();
        Biome biome = (Biome) JOptionPane.showInputDialog(
                null, "Choose a biome:", "Biome Selector",
                JOptionPane.QUESTION_MESSAGE, null, biomes, biomes[0]
        );

        Mob[] mobs = Mob.values();
        Mob mob = (Mob) JOptionPane.showInputDialog(
                null, "Choose a mob:", "Mob Selector",
                JOptionPane.QUESTION_MESSAGE, null, mobs, mobs[0]
        );

        Tool[] tools = Tool.values();
        Tool tool = (Tool) JOptionPane.showInputDialog(
                null, "Choose a weapon:", "Tool Selector",
                JOptionPane.QUESTION_MESSAGE, null, tools, tools[0]
        );

        // --- Build the mad lib ---
        String story =
                "One " + adjective + " morning, " + playerName + " spawned in a " + biome +
                        " biome with nothing but a " + tool + " and " + number + " pieces of " + food + ".\n\n" +
                        "Suddenly, a wild " + mob + " appeared from behind a tree!\n\n" +
                        playerName + " screamed, swung their " + tool + ", and defeated the " + mob +
                        " after " + number + " whole minutes of chaos.\n\n" +
                        "To celebrate, " + playerName + " ate all " + number + " pieces of " + food +
                        " and built a " + adjective + " dirt house.\n\n" +
                        "The " + biome + " biome was never the same again.";

        JOptionPane.showMessageDialog(null, story, "Your Minecraft Mad Lib!", JOptionPane.PLAIN_MESSAGE);
    }
}
