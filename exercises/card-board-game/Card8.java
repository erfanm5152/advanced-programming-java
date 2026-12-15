/**
 * a class for card 8
 *
 * @author emp81
 * @version 0.1
 */
public class Card8 extends Card implements Capable {
    /**
     * create card8
     *
     * @param color color of the card
     */
    public Card8(Dye color) {
        super("8", 8, color);
    }

    /**
     * move of this card
     *
     * @param game game of this card
     */
    @Override
    public void move(Game game) {
        System.out.println(Screen.ANSI_WHITE_BACKGROUND + Screen.ANSI_RED
                + "Card ability 8." + Screen.ANSI_RESET);
        game.previousPlayer();
    }
}
