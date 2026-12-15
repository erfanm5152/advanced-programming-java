
import java.util.Random;
import java.util.Scanner;

/**
 * a class for card2 that extends form card and implements from capable
 *
 * @author emp81
 * @version 0.1
 */
public class Card2 extends Card implements Capable {
    /**
     * create card2
     *
     * @param color color of the card
     */
    public Card2(Dye color) {
        super("2", 2, color);
    }

    /**
     * move of this card
     *
     * @param game game of this card
     */
    @Override
    public void move(Game game) {
        System.out.println(Screen.ANSI_WHITE_BACKGROUND + Screen.ANSI_RED + "Card ability 2." + Screen.ANSI_RESET);
        if (game.currentPlayerIsBot()) {
            moveBot(game);
        } else {
            movePlayer(game);
        }
    }

    /**
     * move of bot in this card
     *
     * @param game game of the card
     */
    public void moveBot(Game game) {
        Player chosen;
        Card randomCard;
        do {
            chosen = game.getPlayerByIndex(new Random().nextInt(game.getSize()));
        } while (game.getCurrentPlayer().equals(chosen));
        randomCard = game.getCurrentPlayer().giveRandomCard();
        System.out.println("chosen card: ");
        System.out.println(randomCard);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(Screen.ANSI_WHITE_BACKGROUND + Screen.ANSI_RED + "Player who receives: "
                + chosen.getName() + Screen.ANSI_RESET);
        chosen.add(randomCard);
    }

    /**
     * move of the player in this card
     *
     * @param game game of this card
     */
    public void movePlayer(Game game) {
        int index;
        Player chosen;
        do {
            game.printPlayers();
            index = chosePlayer(game.getSize());
            chosen = game.getPlayerByIndex(index);
        } while (game.getCurrentPlayer().equals(chosen));
        Card randomCard = game.getCurrentPlayer().giveRandomCard();
        System.out.println("chosen card: ");
        System.out.println(randomCard);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        chosen.add(randomCard);
    }

    /**
     * chose player for give a card
     *
     * @param size number of players
     * @return index of chosen player
     */
    public int chosePlayer(int size) {
        int index = 0;
        do {
            index = new Scanner(System.in).nextInt();
        } while (index > size || index < 1);
        return index - 1;
    }
}
