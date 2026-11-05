package comp3350.kaiwe.presentation;

import android.app.AlertDialog;
import android.content.Context;

import comp3350.kaiwe.R;

/**
 * PomodoroNotificationDisplay
 * Implements ITimerNotificationDisplay and is responsible for displaying
 * to the user when Pomodoro periods/sessions are changed
 */

public class PomodoroNotificationDisplay implements ITimerNotificationDisplay {

    private Context mainContext;

    public PomodoroNotificationDisplay(Context mainContext) {
        this.mainContext = mainContext;
    }

    // Shows a period completion message varying based on the new period
    @Override
    public void periodComplete(boolean onWorkPeriod) {
        int headerId = R.string.BreakNotificationHeader;
        int messageId = R.string.BreakNotificationMessage;
        if (onWorkPeriod) {
            headerId = R.string.WorkNotificationHeader;
            messageId = R.string.WorkNotificationMessage;
        }

        new AlertDialog.Builder(mainContext)
                .setTitle(headerId)
                .setMessage(messageId)
                .setPositiveButton(R.string.PomodoroNotificationBtnMsg, null)
                .setCancelable(false)
                .show();
    }

    // Shows the user a session completion message
    @Override
    public void sessionComplete() {
        new AlertDialog.Builder(mainContext)
                .setTitle(R.string.SessionCompleteNotificationHeader)
                .setMessage(R.string.SessionCompleteNotificationMessage)
                .setPositiveButton(R.string.PomodoroNotificationBtnMsg, null)
                .setCancelable(false)
                .show();
    }
}
