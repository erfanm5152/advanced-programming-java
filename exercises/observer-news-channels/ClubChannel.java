/**
 * The type Club channel.
 *
 * @author emp81
 * @version 0.1
 */
public class ClubChannel extends Channel {
    // club of this channel
    private Club club;

    /**
     * Instantiates a new Club channel.
     *
     * @param name the name
     * @param club the club
     */
    public ClubChannel(String name, Club club) {
        super(name);
        this.club = club;
    }

}
