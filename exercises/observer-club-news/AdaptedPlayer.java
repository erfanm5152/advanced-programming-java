import java.util.Objects;

/**
 * The type Adapted player.
 * This class turns the player into a observable player
 * @author emp81
 * @version 0.1
 */
public class AdaptedPlayer extends Observable {
    // player
    private Player player;

    /**
     * Instantiates a new Adapted player.
     *
     * @param firstName the first name
     * @param lastName  the last name
     * @param id        the id
     * @param age       the age
     */
    public AdaptedPlayer(String firstName, String lastName, String id, int age) {
        this.player = new Player(firstName, lastName, id, age);
    }

    /**
     * Instantiates a new Adapted player.
     *
     * @param player the player
     */
    public AdaptedPlayer(Player player) {
        this.player = player;
    }

    /**
     * convert adapted player to string
     * @return string
     */
    @Override
    public String toString() {
        return player.toString();
    }

    /**
     * check equality
     * @param o second adapted player
     * @return true or false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AdaptedPlayer player1 = (AdaptedPlayer) o;
        return Objects.equals(player, player1.player);
    }

    @Override
    public int hashCode() {
        return Objects.hash(player);
    }
}
