import java.util.ArrayList;

/**
 * The type Matches channel.
 *
 * @author emp81
 * @version 0.1
 */
public class MatchesChannel extends Channel {
    // list of the matches
    private ArrayList<Match> matches;

    /**
     * Instantiates a new Matches channel.
     *
     * @param name    the name
     * @param matches the matches
     */
    public MatchesChannel(String name, ArrayList<Match> matches) {
        super(name);
        this.matches = matches;
    }
}
