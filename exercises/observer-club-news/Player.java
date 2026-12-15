/**
 * The type Player.
 * @author emp81
 * @version 0.1
 */
public class Player extends Person {
    /**
     * Instantiates a new Player.
     *
     * @param firstName the first name
     * @param lastName  the last name
     * @param id        the id
     * @param age       the age
     */
    public Player(String firstName, String lastName, String id, int age) {
        super(firstName, lastName, id, age);
    }

    /**
     * convert player to string
     * @return string of the player
     */
    @Override
    public String toString() {
        return getFirstName() + " " + getLastName();
    }

}
