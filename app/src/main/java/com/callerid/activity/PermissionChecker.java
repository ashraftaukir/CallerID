package com.callerid.activity;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.core.content.ContextCompat;
import android.app.role.RoleManager;

public class PermissionChecker {

    public static void checkPhoneCallPermissions(Context context) {
        boolean hasForegroundServicePhoneCallPermission = false;
        boolean hasManageOwnCallsPermission = false;
        boolean isDefaultDialer = false;

        // Check if FOREGROUND_SERVICE_PHONE_CALL is granted (only for target SDK >= 34)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            hasForegroundServicePhoneCallPermission = 
                ContextCompat.checkSelfPermission(context, Manifest.permission.FOREGROUND_SERVICE_PHONE_CALL) 
                == PackageManager.PERMISSION_GRANTED;
        }

        // Check if MANAGE_OWN_CALLS is granted
        hasManageOwnCallsPermission = 
            ContextCompat.checkSelfPermission(context, Manifest.permission.MANAGE_OWN_CALLS) 
            == PackageManager.PERMISSION_GRANTED;

        // Check if the app holds the DIALER role
        RoleManager roleManager = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
            roleManager = (RoleManager) context.getSystemService(Context.ROLE_SERVICE);
            if (roleManager != null) {
                isDefaultDialer = roleManager.isRoleHeld(RoleManager.ROLE_DIALER);
            }
        }

        // Log the results
        Log.d("PermissionCheck", "FOREGROUND_SERVICE_PHONE_CALL is " + 
            (hasForegroundServicePhoneCallPermission ? "granted" : "denied"));

        Log.d("PermissionCheck", "MANAGE_OWN_CALLS is " + 
            (hasManageOwnCallsPermission ? "granted" : "denied"));

        Log.d("PermissionCheck", "App is " + 
            (isDefaultDialer ? "the default dialer" : "not the default dialer"));
    }
}
