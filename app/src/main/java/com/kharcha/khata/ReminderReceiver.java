package com.kharcha.khata;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/** Alarm bajne par notification dikhata hai, aur phone restart hone par alarm dobara lagata hai. */
public class ReminderReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent intent) {
        String action = intent.getAction();
        if (Intent.ACTION_BOOT_COMPLETED.equals(action)
                || "android.intent.action.MY_PACKAGE_REPLACED".equals(action)) {
            if (Reminders.isEnabled(c)) Reminders.schedule(c);
            return;
        }
        if (Reminders.isEnabled(c)) Reminders.show(c);
    }
}
