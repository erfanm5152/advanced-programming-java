import java.util.ArrayList;
import java.util.Random;

/**
 * a class for board game
 *
 * @author emp81
 * @version 0.1
 */
public class BoardGame {
    //middle card
    private Card playedCard;
    //saved cards
    private ArrayList<Card> savedCards;

    /**
     * create board game
     */
    public BoardGame() {
        this.savedCards = new ArrayList<>();
        createCards();
        setFirstCard();
    }

    /**
     * print middle card
     */
    public void printPlayedCard() {
        System.out.println(playedCard.toString());
    }

    /**
     * set random middle card
     */
    public void setFirstCard() {
        Card temp;
        do {
            temp = getCard(new Random().nextInt(sizeOfSaveCards()));
            playedCard = temp;
        } while (temp instanceof Capable);
    }

    /**
     * create cards
     */
    public void createCards() {
        createColorCard(Dye.BLACK);
        createColorCard(Dye.BLUE);
        createColorCard(Dye.RED);
        createColorCard(Dye.GREEN);

    }

    /**
     * create cards by color
     *
     * @param dye
     */
    public void createColorCard(Dye dye) {
        for (int i = 3; i < 10; i++) {
            if (i == 7 || i == 8) continue;
            savedCards.add(new Card((i + ""), i, dye));
        }
        savedCards.add(new Card("C", 12, dye));
        savedCards.add(new Card("D", 13, dye));
        savedCards.add(new Card2(dye));
        if (dye == Dye.BLACK) {
            savedCards.add(new Card7(dye, 15));
        } else {
            savedCards.add(new Card7(dye, 10));
        }
        savedCards.add(new Card8(dye));
        savedCards.add(new Card10(dye));
        savedCards.add(new CardA(dye));
        savedCards.add(new CardB(dye));
    }

    /**
     * get random card from saved cards to a player
     *
     * @param player
     */
    public void getRandomCard(Player player) {
        player.add(getCard(new Random().nextInt(savedCards.size())));

    }

    /**
     * check card playable
     *
     * @param card
     * @return
     */
    public boolean checkWithPlayedCard(Card card) {
        if (!playedCard.getName().equals("B")) {
            if (card.getColor() == playedCard.getColor() ||
                    card.getName().equals(playedCard.getName()) ||
                    card.getName().equals("B")) {
                return true;
            }
            return false;
        } else {
            CardB temp = (CardB) playedCard;
            if (card.getName().equals(playedCard.getName()) ||
                    card.getColor() == temp.getNextColor()) {
                return true;
            }
            return false;
        }
    }

    /**
     * get a card from saved cards by index
     *
     * @param index
     * @return
     */
    public Card getCard(int index) {
        Card temp = savedCards.get(index);
        savedCards.remove(temp);
        return temp;
    }

    /**
     * number of saved cards
     *
     * @return
     */
    public int sizeOfSaveCards() {
        return savedCards.size();
    }

    /**
     * change middle card with new played card
     *
     * @param newCard
     */
    public void removePlayedCard(Card newCard) {
        savedCards.add(playedCard);
        savedCards.remove(newCard);
        playedCard = newCard;
    }

    /**
     * @return middle card
     */
    public Card getPlayedCard() {
        return playedCard;
    }

    /**
     * convert board game to string
     *
     * @return string of board game
     */
    @Override
    public String toString() {
        return "BoardGame{" +
                "playedCards=" + playedCard +
                ", savedCards=" + savedCards +
                '}';
    }
}
