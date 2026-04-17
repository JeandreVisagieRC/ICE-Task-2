import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StarBanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); //scanner initialization
        System.out.print("Enter your name: "); //user input
        String name = scanner.nextLine().toUpperCase();

        //character database A through Z
        Map<Character, String[]> font = new HashMap<>();//not sure if there's a better way to do this but works well enough

        font.put('A', new String[]{"  ***  ", " *   * ", "*     *", "*******", "*     *"});
        font.put('B', new String[]{"****** ", "*     *", "****** ", "*     *", "****** "});
        font.put('C', new String[]{" ****  ", "*      ", "*      ", "*      ", " ****  "});
        font.put('D', new String[]{"****** ", "*     *", "*     *", "*     *", "****** "});
        font.put('E', new String[]{"*******", "*      ", "****** ", "*      ", "*******"});
        font.put('F', new String[]{"*******", "*      ", "****** ", "*      ", "*      "});
        font.put('G', new String[]{" ****  ", "*      ", "*  ****", "*     *", " ****  "});
        font.put('H', new String[]{"*     *", "*     *", "*******", "*     *", "*     *"});
        font.put('I', new String[]{"*******", "   *   ", "   *   ", "   *   ", "*******"});
        font.put('J', new String[]{"*******", "      *", "      *", "*     *", " ***** "});
        font.put('K', new String[]{"*     *", "*    * ", "****   ", "*    * ", "*     *"});
        font.put('L', new String[]{"*      ", "*      ", "*      ", "*      ", "*******"});
        font.put('M', new String[]{"*     *", "**   **", "* * * *", "*     *", "*     *"});
        font.put('N', new String[]{"*     *", "**    *", "* *   *", "*  *  *", "*     *"});
        font.put('O', new String[]{" ***** ", "*     *", "*     *", "*     *", " ***** "});
        font.put('P', new String[]{"****** ", "*     *", "****** ", "*      ", "*      "});
        font.put('Q', new String[]{" ***** ", "*     *", "*     *", "*    * ", " **** *"});
        font.put('R', new String[]{"****** ", "*     *", "****** ", "*    * ", "*     *"});
        font.put('S', new String[]{" ****  ", "*      ", " ***** ", "      *", " ****  "});
        font.put('T', new String[]{"*******", "   *   ", "   *   ", "   *   ", "   *   "});
        font.put('U', new String[]{"*     *", "*     *", "*     *", "*     *", " ***** "});
        font.put('V', new String[]{"*     *", "*     *", "*     *", " *   * ", "  ***  "});
        font.put('W', new String[]{"*     *", "*     *", "* * * *", "**   **", "*     *"});
        font.put('X', new String[]{"*     *", " *   * ", "  ***  ", " *   * ", "*     *"});
        font.put('Y', new String[]{"*     *", " *   * ", "  ***  ", "   *   ", "   *   "});
        font.put('Z', new String[]{"*******", "     * ", "   *   ", "  *    ", "*******"});
        font.put(' ', new String[]{"       ", "       ", "       ", "       ", "       "});

        // each ASCII character is a 5 string array that is built top to bottom in the terminal
        //for loop to cycle through each character
        for (int row = 0; row < 5; row++) {
            StringBuilder line = new StringBuilder();
            for (char c : name.toCharArray()) {
                if (font.containsKey(c)) {
                    line.append(font.get(c)[row]).append(" ");
                }
            }
            System.out.println(line.toString());
        }

        System.out.println("\nProgram ended.");
        scanner.close();
        System.exit(0);
    }
}