import java.util.Date;
import java.util.Objects;

/**
 * The type Match.
 * extends from observable
 * @author emp81
 * @version 0.1
 */
public class Match extends Observable {
    // host of the match
    private Club host;
    // opponent of the match
    private Club opponent;
    // date of the match
    private Date date;

    /**
     * Instantiates a new Match.
     *
     * @param host     the host
     * @param opponent the opponent
     * @param date     the date
     */
    public Match(Club host, Club opponent, Date date) {
        this.host = host;
        this.opponent = opponent;
        this.date = date;
    }

    /**
     * Gets opponent.
     *
     * @return the opponent
     */
    public Club getOpponent() {
        return opponent;
    }

    /**
     * convert a match to string
     * @return string of the match
     */
    @Override
    public String toString() {
        return host + " vs " + opponent;
    }

    /**
     * check equality of two matches
     * @param o second match
     * @return true or false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Match match = (Match) o;
        return Objects.equals(host, match.host) && Objects.equals(opponent, match.opponent) && Objects.equals(date, match.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(host, opponent, date);
    }
}
