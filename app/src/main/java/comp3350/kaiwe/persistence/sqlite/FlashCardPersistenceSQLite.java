package comp3350.kaiwe.persistence.sqlite;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.exceptions.PersistenceException;


public class FlashCardPersistenceSQLite {
    private final String dbPath;

    public FlashCardPersistenceSQLite(final String dbPath) {
        this.dbPath = dbPath;
    }

    private Connection connection() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:c:" + dbPath);
    }

    private FlashCard fromResultSet(final ResultSet rs) throws SQLException, EmptyPromptException, EmptyAnswerException {
        final String prompt = rs.getString("prompt");
        final String answer = rs.getString("answer");

        return new FlashCard(prompt, answer);
    }

    public List<FlashCard> getAllCards() throws EmptyPromptException, EmptyAnswerException {
        final List<FlashCard> cards = new ArrayList<FlashCard>();
        try (final Connection c = connection()) {
            final Statement st = c.createStatement();
            final ResultSet rs = st.executeQuery("select * from decks");
            while (rs.next()) {
                final FlashCard curr = fromResultSet(rs);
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
