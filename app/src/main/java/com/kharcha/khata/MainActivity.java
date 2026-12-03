package com.kharcha.khata;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;

/** App ki main screen: assets/index.html ko WebView mein dikhati hai. */
public class MainActivity extends Activity {
    private static final int REQ_NOTIF = 7;
    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.parseColor("#8f1d21"));

        web = new WebView(this);
        WebSettings ws = web.getSettings();
        ws.setJavaScriptEnabled(true);
        ws.setDomStorageEnabled(true);      // localStorage: kharchay yahin save hote hain
        ws.setAllowFileAccess(true);
        web.addJavascriptInterface(new Bridge(), "Android");
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");

        Reminders.createChannel(this);
        if (Reminders.isFirstRun(this)) {
            // Pehli dafa: yaad-dihani khud chalu kar do
            Reminders.setEnabled(this, true);
        }
        askNotificationPermission();
    }

    private void askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= 33
                && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, REQ_NOTIF);
        }
    }

    @Override
    public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack();
        else super.onBackPressed();
    }

    /** Web page se Android ke kaam karwane ke liye. */
    class Bridge {
        @JavascriptInterface
        public boolean isReminderOn() {
            return Reminders.isEnabled(MainActivity.this);
        }

        @JavascriptInterface
        public void setReminder(boolean on) {
            Reminders.setEnabled(MainActivity.this, on);
            if (on) runOnUiThread(MainActivity.this::askNotificationPermission);
        }

        @JavascriptInterface
        public void testNotify() {
            Reminders.show(MainActivity.this);
        }

        @JavascriptInterface
        public void share(String text) {
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Kharcha Khata");
            send.putExtra(Intent.EXTRA_TEXT, text);
            Intent chooser = Intent.createChooser(send, "Hisaab share karein");
            runOnUiThread(() -> startActivity(chooser));
        }
    }
}
