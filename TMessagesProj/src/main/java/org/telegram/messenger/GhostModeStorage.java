
package org.telegram.messenger;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class GhostModeStorage {

    private static final String PREFS = "telex_ghost_archive";
    private static final String KEY_MESSAGES = "archived_messages";

    public static void archiveMessage(long dialogId, int messageId, String text) {
        Context context = ApplicationLoader.applicationContext;
        if (context == null || messageId == 0) {
            return;
        }

        SharedPreferences preferences =
                context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);

        String key = dialogId + "_" + messageId;

        try {
            JSONObject message = new JSONObject();
            message.put("dialogId", dialogId);
            message.put("messageId", messageId);
            message.put("text", text == null ? "" : text);
            
            String oldData = preferences.getString(KEY_MESSAGES, "[]");
            JSONArray messages = new JSONArray(oldData);

            boolean exists = false;
            for (int i = 0; i < messages.length(); i++) {
                JSONObject item = messages.getJSONObject(i);
                if (item.optString("key").equals(key)) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                message.put("key", key);
                messages.put(message);
            }

            preferences.edit()
                    .putString(KEY_MESSAGES, messages.toString())
                    .apply();

        } catch (JSONException e) {
            FileLog.e(e);
        }
    }

    public static boolean isArchived(long dialogId, int messageId) {
        Context context = ApplicationLoader.applicationContext;
        if (context == null) {
            return false;
        }

        SharedPreferences preferences =
                context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);

        try {
            JSONArray messages = new JSONArray(
                    preferences.getString(KEY_MESSAGES, "[]")
            );

            String key = dialogId + "_" + messageId;

            for (int i = 0; i < messages.length(); i++) {
                if (messages.getJSONObject(i).optString("key").equals(key)) {
                    return true;
                }
            }
        } catch (JSONException e) {
            FileLog.e(e);
        }

        return false;
    }

    public static List<String> getArchivedTexts() {
        List<String> result = new ArrayList<>();

        Context context = ApplicationLoader.applicationContext;
        if (context == null) {
            return result;
        }

        SharedPreferences preferences =
                context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);

        try {
            JSONArray messages = new JSONArray(
                    preferences.getString(KEY_MESSAGES, "[]")
            );

            for (int i = 0; i < messages.length(); i++) {
                result.add(messages.getJSONObject(i).optString("text", ""));
            }
        } catch (JSONException e) {
            FileLog.e(e);
        }

        return result;
    }

    public static void archiveMessage(MessageObject messageObject) {
        if (messageObject == null || messageObject.messageOwner == null) {
            return;
        }

        long dialogId = messageObject.getDialogId();
        int messageId = messageObject.getId();

        CharSequence messageText = messageObject.messageText;

        archiveMessage(
                dialogId,
                messageId,
                messageText == null ? "" : messageText.toString()
        );
    }
}
