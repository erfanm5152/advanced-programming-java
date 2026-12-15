/**
 * a class for card7 (black & non-black)
 *
 * @author emp81
 * @version 0.1
 */
public class Card7 extends Card implements Capable {
    //show this card is black or not
    boolean isBlack;

    /**
     * create new card 7
     *
     * @param color color of the card
     * @param score score of the card
     */
    public Card7(Dye color, int score) {
        super("7", score, color);
        if (score == 15) {
            isBlack = true;
        } else {
            isBlack = false;
        }
    }

    /**
     * move of this card
     *
     * @param game game of this card
     */
    @Override
    public void move(Game game) {
        System.out.println(Screen.ANSI_WHITE_BACKGROUND + Screen.ANSI_RED +
                "Ability of " + (isBlack ? "black" : "non-black")
                + " card 7" + Screen.ANSI_RESET);
        Player nextPlayer = game.getNextPlayer();
        int numberOfCards = (isBlack ? 4 : 2);
        for (int i = 0; i < numberOfCards; i++) {
            game.getBoardGame().getRandomCard(nextPlayer);
        }
    }
}
