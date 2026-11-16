package comp3350.kaiwe.persistence;

import java.sql.SQLException;
import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

public interface IDeckPersistence {
    List<Deck> getDecksForUser(String username) throws SQLException, EmptyPromptException, EmptyAnswerException;
}
