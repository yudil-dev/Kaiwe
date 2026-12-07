package comp3350.kaiwe.persistence.sqlite;

import static androidx.sqlite.db.SupportSQLiteOpenHelper.*;

import android.content.Context;
import android.database.Cursor;

import androidx.annotation.NonNull;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;

/**
 * Responsible for handing repetitive snippets of code for SQLite persistence implementations.
 */
public abstract class PersistenceSQLite {
    private static final String DB_NAME = "kaiwe.db";
    private static final int DB_REV = 4;

    private static final String CREATE_USERS_TABLE=
    "create table if not exists users(" +
            "username varchar(255) not null unique," +
            "password varchar(255) not null," +
            "lastlogin varchar(255) default ''," +
            "streak integer not null default 0," +
            "currSelectedDeckIndex integer," +
            "foreign key (currSelectedDeckIndex) references decks(id)" +
    ");";
    private static final String CREATE_DECKS_TABLE=
    "create table if not exists decks(" +
        "id integer primary key," +
        "name varchar(255) not null," +
        "owner varchar(255) not null," +
        "foreign key (owner) references users(username)" +
            " on delete cascade" +
    ");";
    private static final String CREATE_CARDS_TABLE=
    "create table if not exists cards(" +
        "id integer primary key," +
        "prompt varchar(255) not null," +
        "answer varchar(255) not null," +
        "deck_id integer not null," +
        "foreign key (deck_id) references decks(id)" +
            " on delete cascade" +
    ");";

    private final SupportSQLiteOpenHelper helper;

    public PersistenceSQLite(Context ctx) {
        this(createHelper(ctx, false));
    }

    public PersistenceSQLite(SupportSQLiteOpenHelper helper) {
        this.helper = helper;
    }

    public static SupportSQLiteOpenHelper createHelper(Context ctx, boolean inMemory) {

        Factory factory = new FrameworkSQLiteOpenHelperFactory();

        SupportSQLiteOpenHelper.Callback callback =
                new SupportSQLiteOpenHelper.Callback(DB_REV) {

                    @Override
                    public void onCreate(@NonNull SupportSQLiteDatabase db) {
                        db.execSQL(CREATE_USERS_TABLE);
                        db.execSQL(CREATE_DECKS_TABLE);
                        db.execSQL(CREATE_CARDS_TABLE);
                        addDefaultAdmin(db);
                    }

                    @Override
                    public void onUpgrade(
                            @NonNull SupportSQLiteDatabase db,
                            int oldVersion,
                            int newVersion) {

                        db.execSQL("DROP TABLE IF EXISTS cards");
                        db.execSQL("DROP TABLE IF EXISTS decks");
                        db.execSQL("DROP TABLE IF EXISTS users");

                        onCreate(db);
                    }
                };

        Configuration cfg = Configuration.builder(ctx)
                .name(inMemory ? null : DB_NAME)
                .callback(callback)
                .build();

        return factory.create(cfg);
    }

//    public PersistenceSQLite(Context ctx, boolean inMemory) {
//        Factory factory = new FrameworkSQLiteOpenHelperFactory();
//
//        // database creation statements, passed into the helper creation.
//        final SupportSQLiteOpenHelper.Callback DB_CALLBACK = new SupportSQLiteOpenHelper.Callback(DB_REV) {
//            @Override
//            public void onCreate(@NonNull SupportSQLiteDatabase db) {
//                db.execSQL(CREATE_USERS_TABLE);
//                db.execSQL(CREATE_DECKS_TABLE);
//                db.execSQL(CREATE_CARDS_TABLE);
//                addDefaultAdmin(db);
//            }
//
//            @Override
//            public void onUpgrade(@NonNull SupportSQLiteDatabase db, int oldVersion, int newVersion) {
//                db.execSQL("DROP TABLE IF EXISTS cards");
//                db.execSQL("DROP TABLE IF EXISTS decks");
//                db.execSQL("DROP TABLE IF EXISTS users");
//                onCreate(db);
//            }
//        };
//
//        Configuration cfg = Configuration.builder(ctx)
//            .name(inMemory ? null : DB_NAME)
//            .callback(DB_CALLBACK)
//            .build();
//        helper = factory.create(cfg);
//    }

    public SupportSQLiteDatabase getWritableDatabase() {
        return helper.getWritableDatabase();
    }
    public SupportSQLiteDatabase getReadableDatabase() {
        return helper.getReadableDatabase();
    }

    /**
     * Executes one query on the database that does not return anything.
     * @param query the query to execute.
     * @param parameters parameterized options for the query.
     */
    public int exec(String query, String[] parameters) {
        int id = -1;
        SupportSQLiteDatabase db = getWritableDatabase();
        if (query != null && query.toLowerCase().contains("returning")) {
            Cursor cursor = db.query(query, parameters);
            if (cursor.moveToNext()) {
                id = cursor.getInt(0);
            }
            cursor.close();
        } else {
            db.execSQL(query, parameters);
        }
        return id;
    }

    /**
     * Ensure a default admin account is created
     * @param db
     */
    private static void addDefaultAdmin(SupportSQLiteDatabase db) {
        db.execSQL("INSERT INTO users (username, password, lastlogin, streak) VALUES (?, ?, ?, ?);", new String[]{"admin", "admin", "", "0"});
        db.execSQL("INSERT INTO decks (name, owner) VALUES (?, ?);", new String[]{"Biology", "admin"});

        String deckId = "1";
        String insertCard = "INSERT INTO cards (prompt, answer, deck_id) VALUES (?, ?, ?);";
        db.execSQL(insertCard, new String[]{"What organelle is known as the powerhouse of the cell?", "Mitochondria", deckId});
        db.execSQL(insertCard, new String[]{"Which organelle is responsible for synthesizing proteins?", "Ribosome", deckId});
        db.execSQL(insertCard, new String[]{"What organelle contains digestive enzymes to break down waste?", "Lysosome", deckId});
        db.execSQL(insertCard, new String[]{"Which organelle modifies, sorts, and packages proteins for secretion?", "Golgi apparatus", deckId});
        db.execSQL(insertCard, new String[]{"What rigid layer outside the plasma membrane provides structure to plant cells?", "Cell wall", deckId});
        db.execSQL(insertCard, new String[]{"Where does photosynthesis take place inside plant cells?", "Chloroplast", deckId});

        db.execSQL("UPDATE users SET currSelectedDeckIndex = 1 WHERE username = ?", new String[]{"admin"});
    }
}
