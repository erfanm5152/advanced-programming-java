import java.util.ArrayList;
import java.util.Objects;

/**
 * The type Club.
 * @author emp81
 * @version 0.1
 */
public class Club extends Observable {
    // name of the club
    private String name;
    // players of the club
    private ArrayList<AdaptedPlayer> players;
    // matches of the club
    private ArrayList<Match> matches;

    /**
     * Instantiates a new Club.
     *
     * @param name the name
     */
    public Club(String name) {
        this.name = name;
        this.players = new ArrayList<>();
        this.matches = new ArrayList<>();
    }

    /**
     * convert club to string
     * @return string of club
     */
    @Override
    public String toString() {
        return name;
    }


    /**
     * Add player.
     *
     * @param player the player
     */
    public void addPlayer(AdaptedPlayer player) {
        players.add(player);
    }

    /**
     * Remove player.
     *
     * @param player the player
     */
    public void removePlayer(AdaptedPlayer player) {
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
     * Follow matches.
     *
     * @param observer the observer
     */
    public void followMatches(Observer observer) {
        for (Match temp : matches) {
            temp.addObserver(observer);
        }
    }

    /**
     * Follow players.
     *
     * @param observer the observer
     */
    public void followPlayers(Observer observer) {
        for (AdaptedPlayer temp : players) {
            temp.addObserver(observer);
        }
    }

    /**
     * Unfollow players.
     *
     * @param observer the observer
     */
    public void unfollowPlayers(Observer observer) {
        for (AdaptedPlayer temp : players) {
            temp.remove(observer);
        }
    }

    /**
     * Unfollow matches.
     *
     * @param observer the observer
     */
    public void unfollowMatches(Observer observer) {
        for (Match temp : matches) {
            temp.remove(observer);
        }
    }

    /**
     * Gets players.
     *
     * @return the players
     */
    public ArrayList<AdaptedPlayer> getPlayers() {
        return players;
    }

    /**
     * Gets matches.
     *
     * @return the matches
     */
    public ArrayList<Match> getMatches() {
        return matches;
    }

    /**
     * check equality of two clubs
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
        for (AdaptedPlayer temp : players) {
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
