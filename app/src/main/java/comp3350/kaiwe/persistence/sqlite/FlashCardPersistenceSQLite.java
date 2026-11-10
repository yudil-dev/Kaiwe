package comp3350.kaiwe.persistence.sqlite;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.exceptions.PersistenceException;


public class FlashCardPersistenceSQLite extends PersistenceSQLite {

    public FlashCardPersistenceSQLite(String dbPath) {
        super(dbPath);
    }

    private FlashCard constructFromResult(final ResultSet rs) throws SQLException, EmptyPromptException, EmptyAnswerException {
        final String prompt = rs.getString("prompt");
        final String answer = rs.getString("answer");

        return new FlashCard(prompt, answer);
    }

    public List<FlashCard> getAllCards() throws EmptyPromptException, EmptyAnswerException {
        final List<FlashCard> cards = new ArrayList<>();
        try (final Connection c = connection()) {
            final Statement st = c.createStatement();
            final ResultSet rs = st.executeQuery("select * from decks");
            while (rs.next()) {
                final FlashCard curr = constructFromResult(rs);
                cards.add(curr);
            }
            rs.close();
            st.close();

            return cards;
        } catch (final SQLException e) {
            throw new PersistenceException(e);
        }
    }


}
