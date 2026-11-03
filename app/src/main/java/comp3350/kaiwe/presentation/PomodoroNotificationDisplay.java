package comp3350.kaiwe.presentation;

import android.app.AlertDialog;
import android.content.Context;

import comp3350.kaiwe.R;

public class PomodoroNotificationDisplay {

    public void showWorkSessionCompleteNotification(Context mainContext) {
        new AlertDialog.Builder(mainContext)
                .setTitle(R.string.BreakNotificationHeader)
                .setMessage(R.string.BreakNotificationMessage)
                .setPositiveButton(R.string.PomodoroNotificationBtnMsg, null)
                .setCancelable(false)
                .show();
    }
}
