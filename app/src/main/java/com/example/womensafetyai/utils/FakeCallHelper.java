package com.example.womensafetyai.utils;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;

public class FakeCallHelper {

    public static void startFakeCall(Activity activity) {

        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:Mom"));

        activity.startActivity(intent);

    }
}