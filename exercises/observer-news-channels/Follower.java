import java.util.ArrayList;

/**
 * The type Follower.
 * @author emp81
 * @version 0.1
 */
public class Follower extends Person implements Observer {
    // list of observers that this follower follow them
    private ArrayList<Observable> beloveds;

    /**
     * Instantiates a new Follower.
     *
     * @param firstName the first name
     * @param lastName  the last name
     * @param id        the id
     * @param age       the age
     */
    public Follower(String firstName, String lastName, String id, int age) {
        super(firstName, lastName, id, age);
        beloveds = new ArrayList<>();
    }

    /**
     * Add beloved.
     *
     * @param observable the observable
     */
    public void addBeloved(Observable observable) {
        beloveds.add(observable);
        observable.addObserver(this);
    }

    /**
     * Remove beloved.
     *
     * @param observable the observable
     */
    public void removeBeloved(Observable observable) {
        beloveds.remove(observable);
        observable.remove(this);
    }

    /**
     * Print beloveds.
     */
    public void printBeloveds() {
        for (Observable temp : beloveds) {
            System.out.println(temp);
        }
    }

    /**
     * update the observer
     * @param news the news
     */
    @Override
    public void update(News news) {
        System.out.println(getFirstName() + " " + getLastName() +
                " received :\n" + news);
    }
}
