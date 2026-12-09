package comp3350.kaiwe.presentation.model;

import android.app.AlertDialog;
import android.content.Context;

import comp3350.kaiwe.R;
import comp3350.kaiwe.presentation.interfaces.ITimerAlertDisplay;

/**
 * PomodoroNotificationDisplay
 * Implements ITimerNotificationDisplay and is responsible for displaying
 * to the user when Pomodoro periods/sessions are changed
 */

public class PomodoroAlertDisplay implements ITimerAlertDisplay {

    private Context mainContext;
    private AlertDialog currentDialog;

    public PomodoroAlertDisplay(Context mainContext) {
        this.mainContext = mainContext;
    }

    // Shows a period completion message varying based on the new period
    @Override
    public void periodComplete(boolean onWorkPeriod) {

        // Remove old alert if it hadn't been acknowledged
        if (this.currentDialog != null && this.currentDialog.isShowing()) {
            this.currentDialog.dismiss();
        }

        int headerId = R.string.BreakNotificationHeader;
        int messageId = R.string.BreakNotificationMessage;
        if (onWorkPeriod) {
            headerId = R.string.WorkNotificationHeader;
            messageId = R.string.WorkNotificationMessage;
        }

        this.currentDialog = new AlertDialog.Builder(mainContext)
                .setTitle(headerId)
                .setMessage(messageId)
                .setPositiveButton(R.string.PomodoroNotificationBtnMsg, null)
                .setCancelable(false)
                .show();
    }

    // Shows the user a session completion message
    @Override
    public void sessionComplete() {

        // Remove old alert if it hadn't been acknowledged
        if (this.currentDialog != null && this.currentDialog.isShowing()) {
            this.currentDialog.dismiss();
        }

        this.currentDialog = new AlertDialog.Builder(mainContext)
                .setTitle(R.string.SessionCompleteNotificationHeader)
                .setMessage(R.string.SessionCompleteNotificationMessage)
                .setPositiveButton(R.string.PomodoroNotificationBtnMsg, null)
                .setCancelable(false)
                .show();
    }
}
