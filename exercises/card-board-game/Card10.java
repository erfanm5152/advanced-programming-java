/**
 * a class for card 10
 *
 * @author emp81
 * @version 0.1
 */
public class Card10 extends Card implements Capable {
    /**
     * create new card 10
     *
     * @param color
     */
    public Card10(Dye color) {
        super("10", 10, color);
    }

    /**
     * move of this card
     *
     * @param game game of this card
     */
    @Override
    public void move(Game game) {
        System.out.println(Screen.ANSI_WHITE_BACKGROUND + Screen.ANSI_RED + "change direction." + Screen.ANSI_RESET);
        switch (game.getDirection()) {
            case CLOCKWISE:
                game.setDirection(Direction.ANTICLOCKWISE);
                break;
            case ANTICLOCKWISE:
                game.setDirection(Direction.CLOCKWISE);
                break;
        }
    }
}
