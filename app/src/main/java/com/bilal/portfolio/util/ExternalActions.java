package com.bilal.portfolio.util;

import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/**
 * Wraps the Android intents used by the app so that every launch is checked
 * and the caller can show feedback when no app can handle the action.
 */
public final class ExternalActions {

    private ExternalActions() {
    }

    /**
     * Opens a web link in the browser or the matching app.
     *
     * @return false when no installed app can handle the link
     */
    public static boolean openUrl(Context context, String url) {
        if (url == null || url.trim().isEmpty()) {
            return false;
        }
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url.trim()));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            return false;
        }
    }

    /**
     * Opens the mail composer for the given address.
     *
     * @return false when no mail app is installed
     */
    public static boolean openEmail(Context context, String emailAddress) {
        if (emailAddress == null || emailAddress.trim().isEmpty()) {
            return false;
        }
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:" + emailAddress.trim()));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            return false;
        }
    }

    /**
     * Copies text to the clipboard.
     *
     * @return true when the value was copied
     */
    public static boolean copyToClipboard(Context context, String label, String text) {
        if (text == null || text.isEmpty()) {
            return false;
        }
        ClipboardManager clipboard =
                (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
        if (clipboard == null) {
            return false;
        }
        clipboard.setPrimaryClip(ClipData.newPlainText(label, text));
        return true;
    }
}
