package comp3350.kaiwe.utility.observer;

public interface Observable {
    void registerObserver(Observer o);

    void notifyObservers();

    void unregisterObserver(Observer o);
}
