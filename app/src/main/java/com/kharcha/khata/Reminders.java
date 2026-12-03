package com.kharcha.khata;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.SystemClock;

/** Har 6 ghante wali yaad-dihani ka saara kaam. */
public final class Reminders {
    static final String CHANNEL = "kharcha_reminder";
    static final long EVERY = 6L * 60 * 60 * 1000;   // 6 ghante
    private static final String PREFS = "kharcha";

    private Reminders() {}

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    static boolean isFirstRun(Context c) {
        boolean first = !prefs(c).contains("on");
        return first;
    }

    static boolean isEnabled(Context c) {
        return prefs(c).getBoolean("on", false);
    }

    static void setEnabled(Context c, boolean on) {
        prefs(c).edit().putBoolean("on", on).apply();
        if (on) schedule(c); else cancel(c);
    }

    private static PendingIntent alarmIntent(Context c) {
        Intent i = new Intent(c, ReminderReceiver.class);
        return PendingIntent.getBroadcast(c, 1, i,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    static void schedule(Context c) {
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        am.setInexactRepeating(AlarmManager.ELAPSED_REALTIME_WAKEUP,
                SystemClock.elapsedRealtime() + EVERY, EVERY, alarmIntent(c));
    }

    static void cancel(Context c) {
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        am.cancel(alarmIntent(c));
    }

    static void createChannel(Context c) {
        NotificationChannel ch = new NotificationChannel(CHANNEL, "Kharcha yaad-dihani",
                NotificationManager.IMPORTANCE_DEFAULT);
        ch.setDescription("Har 6 ghante baad kharcha likhne ki yaad-dihani");
        c.getSystemService(NotificationManager.class).createNotificationChannel(ch);
    }

    static void show(Context c) {
        createChannel(c);
        Intent open = new Intent(c, MainActivity.class)
                .setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent tap = PendingIntent.getActivity(c, 2, open,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        Notification n = new Notification.Builder(c, CHANNEL)
                .setSmallIcon(R.drawable.ic_notify)
                .setContentTitle("Kharcha Khata")
                .setContentText("Aaj ka kharcha likh lein — sirf 10 second lagenge")
                .setContentIntent(tap)
                .setAutoCancel(true)
                .build();
        try {
            c.getSystemService(NotificationManager.class).notify(1, n);
        } catch (SecurityException e) {
            // Notification ki ijazat nahin di gayi
        }
    }
}
