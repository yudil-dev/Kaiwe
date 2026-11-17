package comp3350.kaiwe.objects;

import java.util.HashSet;
import java.util.Set;

public class User {
    private String username;
    private String password;
    private final Set<Deck> decks;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        decks = new HashSet<>();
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

    public Set<Deck> getDecks() {
        return decks;
    }
}
