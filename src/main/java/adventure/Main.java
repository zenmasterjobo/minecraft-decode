package adventure;
import javax.swing.JOptionPane;

/**
 * Entry point — the first thing that runs when you hit Run.
 *
 * <p><strong>Lesson 1:</strong> Practice {@link String}, {@code int}, and {@code boolean}
 * by editing the values passed to {@code new Character(...)}. Output is only in the console.
 */
public class Main {


    public static void main(String[] args) {
        // Collect inputs
        String name      = JOptionPane.showInputDialog("Enter a player name:");
        String adjective = JOptionPane.showInputDialog("Enter an adjective:");
        String animal    = JOptionPane.showInputDialog("Enter an animal:");
        int    number    = Integer.parseInt(JOptionPane.showInputDialog("Enter a number:"));

        String[] colours = {"Red", "Green", "Blue", "Yellow"};

        String colorChoice = (String) JOptionPane.showInputDialog(
                null,
                "Pick your favourite colour:",   // message
                "Colour Picker",                  // title
                JOptionPane.QUESTION_MESSAGE,
                null,
                colours,                          // the list
                colours[0]                        // default selection
        );


        // --- Build the mad lib ---
        String story = """
        %s was mining peacefully when they heard a %s groan.

        %s turned around and saw %d %s zombies walking up to them.

        %s panicked and picked up the nearest %s and threw it at the zombie

        Suddenly the zombie was riding the %s and %s yelled, "oh my... it's a %s jockey!!"

        """.formatted(name, adjective, name, number, colorChoice, name, animal, animal, name, animal);

        JOptionPane.showMessageDialog(null, story, "Your Minecraft Mad Lib!", JOptionPane.PLAIN_MESSAGE);
    }
}
