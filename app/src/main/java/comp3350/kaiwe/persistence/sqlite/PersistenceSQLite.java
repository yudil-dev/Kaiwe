package comp3350.kaiwe.persistence.sqlite;

import static androidx.sqlite.db.SupportSQLiteOpenHelper.*;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;

/**
 * Responsible for handing repetitive snippets of code for SQLite persistence implementations.
 */
public abstract class PersistenceSQLite {
    private static final String DB_NAME = "kaiwe.db;";
    private static final int DB_REV = 1;

    private static final String CREATE_USERS_TABLE=
    "create table if not exists users(" +
        "name varchar(255) not null unique," +
        "password varchar(255) not null" +
    ");";
    private static final String CREATE_DECKS_TABLE=
    "create table if not exists decks(" +
        "name varchar(255) not null unique," +
        "owner varchar(255) not null," +
        "foreign key (owner) references users(name)" +
            "on delete cascade" +
    ");";
    private static final String CREATE_CARDS_TABLE=
    "create table if not exists cards(" +
        "id serial not null unique," +
        "prompt varchar(255) not null," +
        "answer varchar(255) not null," +
        "deck varchar(255) not null," +
        "foreign key (deck) references decks(name)" +
            "on delete cascade" +
    ");";

    private final SupportSQLiteOpenHelper helper;

    public PersistenceSQLite(Context ctx) {
        Factory factory = new FrameworkSQLiteOpenHelperFactory();

        // Database creation statements, passed into the helper creation.
        final SupportSQLiteOpenHelper.Callback DB_CALLBACK = new SupportSQLiteOpenHelper.Callback(DB_REV) {
            @Override
            public void onCreate(@NonNull SupportSQLiteDatabase db) {
                db.execSQL(CREATE_USERS_TABLE);
                db.execSQL(CREATE_DECKS_TABLE);
                db.execSQL(CREATE_CARDS_TABLE);
            }

            @Override
            public void onUpgrade(@NonNull SupportSQLiteDatabase db, int oldVersion, int newVersion) {
                db.execSQL("DROP TABLE IF EXISTS users");
                db.execSQL("DROP TABLE IF EXISTS decks");
                db.execSQL("DROP TABLE IF EXISTS cards");
                onCreate(db);
            }
        };

        Configuration cfg = Configuration.builder(ctx)
            .name(DB_NAME)
            .callback(DB_CALLBACK)
            .build();
        helper = factory.create(cfg);
    }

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
    public void exec(String query, String[] parameters) {
        SupportSQLiteDatabase db = getWritableDatabase();
        db.execSQL(query, parameters);
    }
}
