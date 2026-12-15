import java.util.Random;
import java.util.Scanner;

/**
 * a class for card B
 *
 * @author emp81
 * @version 0.1
 */
public class CardB extends Card implements Capable {
    // show the next card color
    private Dye nextColor;

    /**
     * create new card B
     *
     * @param color color of this card & next card for first
     */
    public CardB(Dye color) {

        super("B", 12, color);
        nextColor = color;
    }

    /**
     * move of this card
     *
     * @param game game of this card
     */
    @Override
    public void move(Game game) {
        if (game.currentPlayerIsBot()) {
            nextColor = choseColorBot();
        } else {
            Dye chosen = choseColor();
            nextColor = chosen;
        }
    }

    /**
     * chose color for bot
     *
     * @return color
     */
    public Dye choseColorBot() {
        int number = new Random().nextInt(4) + 1;
        Dye temp = null;
        switch (number) {
            case 1:
                temp = Dye.BLACK;
                break;
            case 2:
                temp = Dye.RED;
                break;
            case 3:
                temp = Dye.BLUE;
                break;
            case 4:
                temp = Dye.GREEN;
                break;
        }
        return temp;
    }

    /**
     * override to string for show next color
     *
     * @return string of the card
     */
    @Override
    public String toString() {
        return Screen.ANSI_WHITE_BACKGROUND + Screen.ANSI_BLACK + "next color : " + nextColor + Screen.ANSI_RESET + "\n"
                + super.toString();
    }

    /**
     * get next color
     *
     * @return
     */
    public Dye getNextColor() {
        return nextColor;
    }

    /**
     * chose next color for player
     *
     * @return color
     */
    public Dye choseColor() {
        int choice;
        Dye temp = null;
        System.out.println("chose one color: \n" +
                "1)black\n" +
                "2)red\n" +
                "3)blue\n" +
                "4)green");
        do {
            choice = new Scanner(System.in).nextInt();
        } while (choice > 4 || choice < 1);
        switch (choice) {
            case 1:
                temp = Dye.BLACK;
                break;
            case 2:
                temp = Dye.RED;
                break;
            case 3:
                temp = Dye.BLUE;
                break;
            case 4:
                temp = Dye.GREEN;
                break;

        }
        return temp;
    }
}
