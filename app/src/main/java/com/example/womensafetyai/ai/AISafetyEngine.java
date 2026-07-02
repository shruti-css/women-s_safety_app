package com.example.womensafetyai.ai;

import android.app.Activity;
import android.widget.Toast;

import java.util.Calendar;

public class AISafetyEngine {

    public static void checkSafety(Activity activity) {

        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);

        // AI rule: Late night detection
        if (hour >= 22 || hour <= 5) {

            Toast.makeText(activity,
                    "⚠ Unsafe Time Detected. Stay Alert!",
                    Toast.LENGTH_LONG).show();
        }
    }
}