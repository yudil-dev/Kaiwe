package comp3350.kaiwe.persistence.interfaces;

import java.sql.SQLException;
import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

public interface IDeckPersistence {
    List<Deck> getDecksForUser(String username) throws SQLException, EmptyPromptException, EmptyAnswerException;

    void addDeck(User currUser, Deck deck) throws SQLException;
}