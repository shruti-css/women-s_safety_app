package com.example.womensafetyai.utils;

import android.content.Context;
import android.telephony.SmsManager;
import android.widget.Toast;

public class SMSHelper {

    public static void sendSMS(Context context, String phoneNumber, String message) {

        try {

            SmsManager smsManager = SmsManager.getDefault();

            // split long message if needed
            smsManager.sendMultipartTextMessage(
                    phoneNumber,
                    null,
                    smsManager.divideMessage(message),
                    null,
                    null
            );

            Toast.makeText(context,
                    "SOS SMS Sent!",
                    Toast.LENGTH_LONG).show();

        } catch (Exception e) {

            Toast.makeText(context,
                    "SMS Failed: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();

            e.printStackTrace();
        }
    }
}