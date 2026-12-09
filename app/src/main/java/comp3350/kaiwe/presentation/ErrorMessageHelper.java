package comp3350.kaiwe.presentation;

import android.content.Context;

/**
 * ErrorMessageHelper
 * Helper class for displaying error messages and reducing
 * duplicated code
 */

public class ErrorMessageHelper {
    public static void displayError(Context context, String displayMessage) {
        new androidx.appcompat.app.AlertDialog.Builder(context)
                .setTitle("Error")
                .setMessage(displayMessage)
                .setCancelable(false)
                .setPositiveButton("OK", (dialog, which) -> {
                    throw new RuntimeException(displayMessage);
                })
                .show();
    }
}
