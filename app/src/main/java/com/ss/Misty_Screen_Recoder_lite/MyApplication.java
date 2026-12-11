package com.ss.Misty_Screen_Recoder_lite;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.preference.PreferenceManager;

public class MyApplication extends Application {
    private static MyApplication instance;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;

        // Apply dark mode based on saved preference
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        boolean isDarkMode = prefs.getBoolean("key_dark_mode", false);
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        RecordingSettings.migrate(this);

        // The Quick Settings tile is an "active" tile: it only refreshes when we ask.
        // A fresh process means any earlier recording is gone, so resync it now.
        RecordTileService.requestUpdate(this);
    }
    
    public static MyApplication getInstance() {
        return instance;
    }
} 