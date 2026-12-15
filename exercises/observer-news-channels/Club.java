import java.util.ArrayList;
import java.util.Objects;

/**
 * The type Club.
 *
 * @author emp81
 * @version 0.1
 */
public class Club {
    // name of the club
    private String name;
    // players of the club
    private ArrayList<Player> players;
    // matches of the club
    private ArrayList<Match> matches;
    // channels of the club
    private Channel[] channels;


    /**
     * Instantiates a new Club.
     *
     * @param name the name
     */
    public Club(String name) {
        this.name = name;
        this.players = new ArrayList<>();
        this.matches = new ArrayList<>();
        channels = new Channel[]{new ClubChannel("club channel", this),
                new PlayersChannel("players channel", players),
                new MatchesChannel("matches channel", matches)};
    }

    /**
     * convert club to string
     *
     * @return string of club
     */
    @Override
    public String toString() {
        return name;
    }

    /**
     * Get club channel channel.
     *
     * @return the channel
     */
    public Channel getCLubChannel() {
        return channels[0];
    }

    /**
     * Get players channel.
     *
     * @return the channel
     */
    public Channel getPlayersChannel() {
        return channels[1];
    }

    /**
     * Get matches channel.
     *
     * @return the channel
     */
    public Channel getMatchesChannel() {
        return channels[2];
    }

    /**
     * Club notify.
     *
     * @param news the news
     */
    public void clubNotify(News news) {
        channels[0].notify(news);
    }

    /**
     * Players notify.
     *
     * @param news the news
     */
    public void playersNotify(News news) {
        channels[1].notify(news);
    }

    /**
     * Matches notify.
     *
     * @param news the news
     */
    public void MatchesNotify(News news) {
        channels[2].notify(news);
    }

    /**
     * Add player.
     *
     * @param player the player
     */
    public void addPlayer(Player player) {
        players.add(player);
    }

    /**
     * Remove player.
     *
     * @param player the player
     */
    public void removePlayer(Player player) {
        players.remove(player);
    }

    /**
     * Add match.
     *
     * @param match the match
     */
    public void addMatch(Match match) {
        if (!match.getOpponent().equals(this)) {
            matches.add(match);
        }
    }

    /**
     * Remove match.
     *
     * @param match the match
     */
    public void removeMatch(Match match) {
        matches.remove(match);
    }

    /**
     * check equality of two clubs
     *
     * @param o second club
     * @return true or false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Club club = (Club) o;
        return Objects.equals(name, club.name) && Objects.equals(players, club.players) && Objects.equals(matches, club.matches);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, players, matches);
    }

    /**
     * Print players.
     */
    public void printPlayers() {
        for (Player temp : players) {
            System.out.println(temp);
        }
    }

    /**
     * Print matches.
     */
    public void printMatches() {
        for (Match temp : matches) {
            System.out.println(temp);
        }
    }
}
