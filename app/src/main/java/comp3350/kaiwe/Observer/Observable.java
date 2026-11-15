package comp3350.kaiwe.Observer;

public interface Observable {
    void registerObserver(Observer o);

    void notifyObservers();

    void unregisterObserver(Observer o);
}
