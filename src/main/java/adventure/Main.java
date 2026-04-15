package adventure;

/**
 * Entry point — the first thing that runs when you hit Run.
 *
 * <p><strong>Lesson 2:</strong> Edit {@code new Character(...)} using {@link ArmorType}
 * and {@link BasicColor}. Output is printed in the console only (no HTML yet).
 */
public class Main {

    public static void main(String[] args) {
        Character steve = new Character(
            "Steve",              // name
            20,                   // health (max is 20)
            ArmorType.LEATHER,    // armor: NONE, LEATHER, CHAINMAIL, IRON, GOLD, DIAMOND, NETHERITE
            3,                    // skin tone: 1 = lightest ... 6 = darkest
            BasicColor.BLUE,      // eye color — pick from BasicColor
            true                  // hasSword
        );

        System.out.println(steve);
    }
}
