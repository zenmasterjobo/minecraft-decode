package adventure;

/**
 * Entry point — the first thing that runs when you hit Run.
 *
 * <p><strong>Lesson 1:</strong> Practice {@link String}, {@code int}, and {@code boolean}
 * by editing the values passed to {@code new Character(...)}. Output is only in the console.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("hello world!");

        int number = 4;
        float decimal = 4.52f;
        double mcdouble = 4.4;
        boolean isNice = false;
        char letter = 'D';
        String food = "hamburger";
        System.out.println(number);
        System.out.println(decimal);
        System.out.println(mcdouble);
        System.out.println(isNice);
        System.out.println(letter);
        System.out.println("food: " + food);

//        Character hero = new Character(
//            "Steve",   // name — change to yours
//            20,        // health (try another number from 0 to 20)
//            true       // hasSword — try false
//        );
//
//        System.out.println(hero);
    }
}
