package adventure;

/**
 * Entry point — the first thing that runs when you hit Run.
 *
 * <p><strong>Lesson 1:</strong> Practice {@link String}, {@code int}, and {@code boolean}
 * by editing the values passed to {@code new Character(...)}. Output is only in the console.
 */
public class Main {

    public static void main(String[] args) {
        Character hero = new Character(
            "Steve",   // name — change to yours
            20,        // health (try another number from 0 to 20)
            true       // hasSword — try false
        );

        System.out.println(hero);
    }
}
