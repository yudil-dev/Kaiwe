package comp3350.kaiwe.objects;

import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class User {
    private String username;
    private String password;
    private final Set<Deck> decks;
    private Deck currDeck;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        decks = new HashSet<>();
        currDeck = null;
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String to) {
        this.password = to;
    }

    public void setUsername(String to) {
        this.username = to;
    }

    @Override
    public boolean equals(Object other) {
        boolean isEqual = false;

        if (other instanceof User) {
            User thatUser = (User) other;

            if (this.username == null || thatUser.getUsername() == null) {
                isEqual = Objects.equals(this.username, thatUser.getUsername());
            } else {
                isEqual = thatUser.getUsername().equalsIgnoreCase(this.username);
            }

        }

        return isEqual;
    }

    @Override
    public int hashCode() {
        String lowerCaseUsername;

        if (this.username != null) {
            lowerCaseUsername = this.username.toLowerCase();
        } else {
            lowerCaseUsername = null;
        }

        return Objects.hash(lowerCaseUsername);
    }

    public void addDeck(Deck d) {
        decks.add(d);
        if (currDeck == null) {
            currDeck = d;
        }
    }

    public void removeDeck(Deck d) {
        decks.remove(d);
    }

    public boolean containsDeck(Deck d) {
        return decks.contains(d);
    }

    public Set<Deck> getDecks() {
        return decks;
    }
    public void setCurrDeck(Deck deck) {
        currDeck = deck;
    }

    public Deck getCurrDeck() {
        return currDeck;
    }
}
