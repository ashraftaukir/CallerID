package com;

import android.app.Application;

public class MainApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
            com.callerid.utils.AppLogger.log(getApplicationContext(), "Uncaught exception in thread: " + thread.getName(), throwable);
        });
    }

}
