package com.callerid.utils;

import android.content.Context;
import android.util.Log;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AppLogger {
    private static final String LOG_TAG = "AppLogger";
    private static final String LOG_FILE_NAME = "app_log.txt";

    public static void log(Context context, String message) {
        logToFile(context, message, null);
    }

    public static void log(Context context, String message, Throwable throwable) {
        logToFile(context, message, throwable);
    }

    private static void logToFile(Context context, String message, Throwable throwable) {
        String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
        StringBuilder logEntry = new StringBuilder();
        logEntry.append(timeStamp).append(" - ").append(message);
        if (throwable != null) {
            logEntry.append("\n").append(Log.getStackTraceString(throwable));
        }
        logEntry.append("\n");
        try {
            File logFile = new File(context.getFilesDir(), LOG_FILE_NAME);
            FileWriter writer = new FileWriter(logFile, true);
            writer.append(logEntry.toString());
            writer.close();
        } catch (IOException e) {
            Log.e(LOG_TAG, "Failed to write log", e);
        }
    }
} 