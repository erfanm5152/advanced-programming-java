import java.util.Objects;

/**
 * a class for cards
 *
 * @author emp81
 * @version 0.1
 */
public class Card {
    // name of the card
    private String name;
    // score of the card
    private int score;
    // color of the card
    private Dye color;

    /**
     * create new card by name & score & color
     *
     * @param name  name of the card
     * @param score score of the card
     * @param color color of the card
     */
    public Card(String name, int score, Dye color) {
        this.name = name;
        this.score = score;
        this.color = color;
    }

    /**
     * get name
     *
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * get score
     *
     * @return score
     */
    public int getScore() {
        return score;
    }

    /**
     * get color
     *
     * @return color
     */
    public Dye getColor() {
        return color;
    }

    /**
     * compare two card
     *
     * @param o card2
     * @return true or false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Card card = (Card) o;
        return name == card.name && score == card.score && color == card.color;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, score, color);
    }

    /**
     * for convert a card to string
     *
     * @return a string
     */
    private String cardString() {
        String temp = "______" + "\n| " + name + (name.length() == 1 ? "  |" : " |") + "\n------\n";
        return temp;
    }

    /**
     * for convert a card to string
     *
     * @return string of card
     */

    @Override
    public String toString() {
        String temp = "";
        switch (color) {
            case BLACK:
                temp += Screen.ANSI_BLACK_BACKGROUND + Screen.ANSI_WHITE + cardString() + Screen.ANSI_RESET;
                break;
            case RED:
                temp += Screen.ANSI_RED_BACKGROUND + Screen.ANSI_BLACK + cardString() + Screen.ANSI_RESET;
                break;
            case BLUE:
                temp += Screen.ANSI_CYAN_BACKGROUND + Screen.ANSI_BLACK + cardString() + Screen.ANSI_RESET;
                break;
            case GREEN:
                temp += Screen.ANSI_GREEN_BACKGROUND + Screen.ANSI_BLACK + cardString() + Screen.ANSI_RESET;
                break;
        }
        return temp;
    }
}
