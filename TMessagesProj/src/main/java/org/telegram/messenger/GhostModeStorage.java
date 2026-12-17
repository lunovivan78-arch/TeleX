package org.telegram.messenger;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class GhostModeStorage {

    private static final String PREFS = "telex_ghost_archive";
    private static final String KEY_MESSAGES = "archived_messages";

    public static void archiveMessage(long dialogId, int messageId) {
        Context context = ApplicationLoader.applicationContext;
        if (context == null || messageId == 0) {
            return;
        }

        SharedPreferences preferences =
                context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);

        Set<String> messages = new HashSet<>(
                preferences.getStringSet(KEY_MESSAGES, new HashSet<>())
        );

        messages.add(dialogId + "_" + messageId);

        preferences.edit()
                .putStringSet(KEY_MESSAGES, messages)
                .apply();
    }

    public static boolean isArchived(long dialogId, int messageId) {
        Context context = ApplicationLoader.applicationContext;
        if (context == null) {
            return false;
        }

        SharedPreferences preferences =
                context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);

        Set<String> messages =
                preferences.getStringSet(KEY_MESSAGES, new HashSet<>());

        return messages.contains(dialogId + "_" + messageId);
    }
}
