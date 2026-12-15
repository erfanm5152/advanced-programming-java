/**
 * a class fo card A
 *
 * @author emp81
 * @version 0.1
 */
public class CardA extends Card implements Capable {
    /**
     * create new card A
     *
     * @param color color of this card
     */
    public CardA(Dye color) {
        super("A", 11, color);
    }

    /**
     * move of this card
     *
     * @param game game of this card
     */
    @Override
    public void move(Game game) {
        game.nextPlayer();
        System.out.println(Screen.ANSI_WHITE_BACKGROUND + Screen.ANSI_RED +
                "The next player ( " + game.getCurrentPlayer().getName()
                + " )missed his turn." + Screen.ANSI_RESET);
    }
}
