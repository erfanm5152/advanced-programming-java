import java.util.ArrayList;

/**
 * The type Players channel.
 *
 * @author emp81
 * @version 0.1
 */
public class PlayersChannel extends Channel {
    // list of the players
    private ArrayList<Player> players;

    /**
     * Instantiates a new Players channel.
     *
     * @param name    the name
     * @param players the players
     */
    public PlayersChannel(String name, ArrayList<Player> players) {
        super(name);
        this.players = players;
    }
}
