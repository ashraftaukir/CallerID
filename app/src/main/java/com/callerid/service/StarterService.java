package com.callerid.service;

import static androidx.core.content.ContextCompat.startForegroundService;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;

import androidx.core.content.ContextCompat;

import com.callerid.activity.StarterServiceActivity;

public class StarterService extends BroadcastReceiver {

    @SuppressLint("UnsafeProtectedBroadcastReceiver")
    @Override
    public void onReceive(Context context, Intent intent) {
        onStartService(context);
    }

    public static void onStartService(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            try {
                startForegroundService(context, new Intent(context, OverlayService.class));
            } catch (android.app.ForegroundServiceStartNotAllowedException e) {
                Log.e("StarterService", "ForegroundServiceStartNotAllowedException: " + e.getMessage());
                // Optionally notify user or fallback
            } catch (Exception e) {
                Log.e("StarterService", "Exception while starting foreground service: " + e.getMessage());
            }
        }
        else context.startActivity(new Intent(context, StarterServiceActivity.class));
    }
}