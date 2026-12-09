package comp3350.kaiwe;

import android.app.Application;

import comp3350.kaiwe.logic.user.AccountManager;
import comp3350.kaiwe.logic.pomodoro.IPomodoroTimerNotifier;
import comp3350.kaiwe.logic.pomodoro.ITimerBuilder;
import comp3350.kaiwe.logic.user.LoginManager;
import comp3350.kaiwe.logic.pomodoro.PomodoroTimerManager;
import comp3350.kaiwe.logic.SessionManager;
import comp3350.kaiwe.persistence.PersistenceFactory;
import comp3350.kaiwe.utility.androidWrappers.AndroidTimerBuilder;

/**
 * Global application class. Creates the logic classes once on startup and hands
 * them out; it contains no logic of its own.
 */
public class AppManager extends Application {

    private LoginManager loginManager;
    private AccountManager accountManager;
    private SessionManager sessionManager;
    private PomodoroTimerManager pomodoroTimerManager;

    @Override
    public void onCreate() {
        super.onCreate();

        PersistenceFactory persistence = new PersistenceFactory(getApplicationContext());

        loginManager = new LoginManager(persistence.getUserPersistence());
        accountManager = new AccountManager(persistence.getUserPersistence(),
                persistence.getDeckPersistence(), persistence.getFlashCardPersistence());
        sessionManager = new SessionManager(loginManager, persistence.getUserPersistence(),
                persistence.getDeckPersistence(), persistence.getFlashCardPersistence());
    }

    public LoginManager getLoginManager() {
        return loginManager;
    }

    public AccountManager getAccountManager() {
        return accountManager;
    }

    public SessionManager getSessionManager() {
        return sessionManager;
    }

    // The timer needs a notifier from the UI, so it can't be built in onCreate.
    public void setPomodoroTimerManager(IPomodoroTimerNotifier timerNotifier) {
        ITimerBuilder timerBuilder = new AndroidTimerBuilder();
        this.pomodoroTimerManager = new PomodoroTimerManager(timerNotifier, timerBuilder);
    }

    public PomodoroTimerManager getPomodoroTimerManager() {
        return pomodoroTimerManager;
    }
}
