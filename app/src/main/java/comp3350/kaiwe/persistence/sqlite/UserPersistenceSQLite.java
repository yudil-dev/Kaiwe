package comp3350.kaiwe.persistence.sqlite;

import android.content.Context;
import android.database.Cursor;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;

public class UserPersistenceSQLite extends PersistenceSQLite implements IUserPersistence {
    final static String READ_QUERY = "select * from users where username=?";
    final static String ADD_QUERY = "insert into users(username, password, lastlogin, streak) values (?, ?, ?, ?)";
    final static String UPDATE_QUERY = "update users set currSelectedDeckIndex = ? WHERE username = ?";
    final static String READ_LAST_SELECTED_QUERY = "select currSelectedDeckIndex from users WHERE username = ?";
    final static String UPDATE_PASSWORD = "update users set password = ? where username = ?";
    final static String UPDATE_STREAK_QUERY = "update users set lastlogin = ?, streak = ? where username = ?";

    final private IDeckPersistence getDecks;

    public UserPersistenceSQLite(Context ctx, IDeckPersistence deckPersistence) {
        super(ctx);
        this.getDecks = deckPersistence;
    }

    public UserPersistenceSQLite(SupportSQLiteOpenHelper helper) {
        super(helper);
        getDecks = new DeckPersistenceSQLite(helper);
    }

    @Override
    public User getOneUser(String username) throws EmptyPromptException, EmptyAnswerException {

        SupportSQLiteDatabase db = getReadableDatabase();

        String[] parameters = {username};
        Cursor cursor = db.query(READ_QUERY, parameters);
        User result = null;

        if(cursor.moveToNext()) {
            String password = cursor.getString(1);
            String lastLogin = cursor.getString(2);
            int streak = cursor.getInt(3);

            result = new User(username, password);
            result.setLastLogin(lastLogin);
            result.setStreak(streak);

            List<Deck> allDecks = getDecks.getDecksForUser(username);
            for(int i = 0; i < allDecks.size() ; i++) {
                result.addDeck(allDecks.get(i));
            }

            int selectedDeckId = getLastSelectedDeckId(username);

            // Ensure the selected deck is that last deck selected
            for (Deck deck : allDecks) {
                if (deck.getID() == selectedDeckId) {
                    result.setLastSelectedDeck(deck);
                }
            }
        }
        cursor.close();

        return result;
    }

    @Override
    public void saveUser(User user) {
        String[] parameters = new String[4];
        parameters[0] = user.getUsername();
        parameters[1] = user.getPassword();
        parameters[2] = user.getLastLogin() != null ? user.getLastLogin() : "";
        parameters[3] = "" + user.getStreak();

        exec(ADD_QUERY, parameters);
    }

    @Override
    public void updateUserStreak(User user) {
        if (user != null && user.getUsername() != null) {
            String[] parameters = new String[3];
            parameters[0] = user.getLastLogin() != null ? user.getLastLogin() : "";
            parameters[1] = "" + user.getStreak();
            parameters[2] = user.getUsername();

            exec(UPDATE_STREAK_QUERY, parameters);
        }
    }

    @Override
    public void updateSelectedDeck(int deckId, String username) {
        String[] parameters = new String[2];
        parameters[0] = "" + deckId;
        parameters[1] = username;

        exec(UPDATE_QUERY, parameters);
    }

    @Override
    public int getLastSelectedDeckId(String username) {
        SupportSQLiteDatabase db = getReadableDatabase();
        String[] parameters = {username};
        Cursor cursor = db.query(READ_LAST_SELECTED_QUERY, parameters);
        int result = -1;

        if(cursor.moveToNext()) {
            result = cursor.getInt(0);
        }
        cursor.close();

        return result;
    }

    public void updatePassword(String username, String newPassword) {
        String[] parameters = new String[2];
        parameters[0] = newPassword;
        parameters[1] = username;

        exec(UPDATE_PASSWORD, parameters);
    }
}
