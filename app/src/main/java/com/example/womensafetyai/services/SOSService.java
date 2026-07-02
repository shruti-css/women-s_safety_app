package com.example.womensafetyai.services;

import android.app.Activity;
import android.widget.Toast;

import com.example.womensafetyai.utils.LocationHelper;

public class SOSService {

    public static void triggerSOS(Activity activity) {
        Toast.makeText(activity,"SOS Triggered", Toast.LENGTH_LONG).show();
        LocationHelper.getLocationAndSendSMS(activity);
        LocationHelper.startLiveTracking(activity);
    }
}