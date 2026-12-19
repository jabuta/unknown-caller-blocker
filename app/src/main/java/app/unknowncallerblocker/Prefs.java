package app.unknowncallerblocker;

import android.content.Context;
import android.content.SharedPreferences;

final class Prefs {
    private static final String PAUSED = "paused";

    private Prefs() {}

    static boolean isPaused(Context context) {
        return prefs(context).getBoolean(PAUSED, false);
    }

    static void setPaused(Context context, boolean paused) {
        prefs(context).edit().putBoolean(PAUSED, paused).apply();
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences("settings", Context.MODE_PRIVATE);
    }
}
