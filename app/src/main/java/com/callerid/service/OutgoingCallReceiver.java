package com.callerid.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class OutgoingCallReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        // Get the outgoing phone number
        String outgoingNumber = intent.getStringExtra(Intent.EXTRA_PHONE_NUMBER);
        Log.d("OutgoingCallReceiver", "Outgoing call to: " + outgoingNumber);
        if (outgoingNumber != null && !outgoingNumber.isEmpty()) {
            try {
                Intent serviceIntent = new Intent(context, OverlayService.class);
                serviceIntent.putExtra("number", outgoingNumber);
                serviceIntent.putExtra("callType", "Outgoing Call");
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    context.startForegroundService(serviceIntent);
                } else {
                    context.startService(serviceIntent);
                }
            } catch (Exception e) {
                Log.e("OutgoingCallReceiver", "Failed to start OverlayService for outgoing call", e);
            }
        }
    }
}
