package adventure;

/**
 * This is the entry point — the first thing that runs when you hit "Play."
 *
 * Right now it creates Steve. YOUR JOB is to change this code so it creates
 * a character that represents YOU instead.
 *
 * Things to try:
 *   1. Change the name from "Steve" to your name
 *   2. Set skin tone from 1 (lightest) to 6 (darkest)
 *   3. Pick eye color from {@link BasicColor} (e.g. BasicColor.BLUE)
 *   4. Change armor with {@link ArmorType} — torso and leg colors follow the armor!
 *   5. Set hasSword to false and see what happens
 *
 * After you make changes, run this file again. The console prints the full path
 * and a file:// link you can copy into your browser to view the sheet.
 *
 * <p><strong>Lesson 3:</strong> {@link CharacterViewer} reads {@code character-template.html},
 * fills placeholders like {@code {{NAME}}}, and writes {@code my-character.html}.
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
        System.out.println();

        CharacterViewer.generateHTML(steve, "my-character.html");
    }
}
