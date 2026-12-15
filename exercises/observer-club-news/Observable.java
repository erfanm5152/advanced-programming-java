import java.util.ArrayList;
import java.util.Objects;

/**
 * a class for Observable.
 * @author emp81
 * @version 0.1
 */
public abstract class Observable {
    // list of the observers
    private ArrayList<Observer> observers;

    /**
     * Instantiates a new Observable.
     */
    public Observable() {
        this.observers = new ArrayList<>();
    }

    /**
     * Add observer.
     *
     * @param observer the observer
     */
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    /**
     * Remove observer.
     *
     * @param observer the observer
     */
    public void remove(Observer observer) {
        observers.remove(observer);
    }

    /**
     * Notify to observers.
     *
     * @param news the news
     */
    public void notify(News news) {
        for (Observer temp : observers) {
            temp.update(news);
        }
    }

    /**
     * check equality of two observers
     * @param o second observer
     * @return true or false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Observable that = (Observable) o;
        return Objects.equals(observers, that.observers);
    }

    @Override
    public int hashCode() {
        return Objects.hash(observers);
    }
}
