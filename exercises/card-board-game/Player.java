import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

/**
 * a class for player of the game
 * @author emp81
 * @version 0.1
 */
public class Player {
    //name of the player
    private String name;
    //list of cards of the player
    private ArrayList<Card> cards;
    //score of the player
    private int score;;

    /**
     * create new player by name
     * @param name name of the player
     */
    public Player(String name) {
        this.name=name;
        this.cards = new ArrayList<>();
        this.score =0;
    }

    /**
     * get name of the player
     * @return name of the player
     */
    public String getName() {
        return name;
    }

    /**
     * @return size of cards of the player
     */
    public int sizeOfCards(){
        return cards.size();
    }

    /**
     * add card to list of cards of player
     * @param card
     */
    public void add(Card card){
        cards.add(card);
    }

    /**
     * remove a card from list of the player cards
     * @param card
     */
    public void remove(Card card){
        cards.remove(card);
    }

    /**
     * @return get list of the cards of player
     */
    public ArrayList<Card> getCards() {
        return cards;
    }

    /**
     * show cards of player
     */
    public void showCards(){
        int i=1;
        for (Card card:cards) {
            System.out.println(i+")\n"+card);
            i++;
        }
    }

    /**
     * get card by index
     * @param index index of card
     * @return card
     */
    public Card getCard(int index){
        return cards.get(index);
    }

    /**
     * check index of cards
     * @param index
     * @return
     */
    public boolean indexPermissibility(int index){
        if (index>=sizeOfCards()||index<0){return false;}
        return true;
    }

    /**
     * calculate scores
     */
    public void calculateScore(){
        int temp=0;
        for (Card card:cards) {
            temp+=card.getScore();
        }
        this.score=temp;
    }

    /**
     * give random card from list of cards of player
     * @return card
     */
    public Card giveRandomCard(){
        Card temp = cards.get(new Random().nextInt(sizeOfCards()));
        remove(temp);
        return temp;
    }

    /**
     * @return scores of player
     */
    public int getScore() {
        return score;
    }

    /**
     * check equality
     * @param o
     * @return
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return Objects.equals(name, player.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    /**
     * convert player to string
     * @return
     */
    @Override
    public String toString() {
        return name+"  "+score;
    }
}
