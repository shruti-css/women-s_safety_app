package com.example.womensafetyai.activities;

import android.Manifest;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.widget.Button;
import android.widget.Toast;
import android.view.animation.AccelerateDecelerateInterpolator;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.womensafetyai.R;
import com.example.womensafetyai.ai.AISafetyEngine;
import com.example.womensafetyai.services.SOSService;

import java.util.ArrayList;
import com.example.womensafetyai.utils.SirenHelper;

public class MainActivity extends AppCompatActivity {

    private Button btnSOS, btnFakeCall, btnContacts,btnSiren;

    private static final int PERMISSION_CODE = 1;
    private static final int VOICE_REQUEST_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🔗 Link UI
        btnSOS = findViewById(R.id.btnSOS);
        btnFakeCall = findViewById(R.id.btnFakeCall);
        btnContacts = findViewById(R.id.btnContacts);
        btnSiren = findViewById(R.id.btnSiren);

        // 🚨 SOS Button
        btnSOS.setOnClickListener(v -> {
            SOSService.triggerSOS(MainActivity.this);
        });

        // 📞 Fake Call
        btnFakeCall.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, FakeCallActivity.class));
        });

        // 👥 Emergency Contacts
        btnContacts.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, EmergencyContactListActivity.class));
        });

        btnSiren.setOnClickListener(v -> {

            if (SirenHelper.isPlaying()) {

                SirenHelper.stopSiren();
                btnSiren.setText("🚨 Start Siren");
                btnSiren.setBackgroundTintList(ColorStateList.valueOf(Color.BLACK));

            } else {

                SirenHelper.startSiren(this);
                btnSiren.setText("⛔ Stop Siren");
                btnSiren.setBackgroundTintList(ColorStateList.valueOf(Color.RED));
            }

        });

        // 🤖 AI Safety Check
        AISafetyEngine.checkSafety(this);

        // 🔐 Permissions
        checkAndRequestPermissions();

        // 🔥 SOS Pulse Animation (CORRECT WAY)
        startSOSAnimation();
    }

    // 🔥 Animation Method
    private void startSOSAnimation() {

        ObjectAnimator scaleX = ObjectAnimator.ofFloat(btnSOS, "scaleX", 1f, 1.1f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(btnSOS, "scaleY", 1f, 1.1f);

        scaleX.setDuration(800);
        scaleY.setDuration(800);

        scaleX.setRepeatCount(ValueAnimator.INFINITE);
        scaleY.setRepeatCount(ValueAnimator.INFINITE);

        scaleX.setRepeatMode(ValueAnimator.REVERSE);
        scaleY.setRepeatMode(ValueAnimator.REVERSE);

        scaleX.setInterpolator(new AccelerateDecelerateInterpolator());
        scaleY.setInterpolator(new AccelerateDecelerateInterpolator());

        scaleX.start();
        scaleY.start();
    }

    // 🔐 Permission Handling
    private void checkAndRequestPermissions() {

        String[] permissions = {
                Manifest.permission.SEND_SMS,
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.CALL_PHONE
        };

        boolean allGranted = true;

        for (String permission : permissions) {
            if (ContextCompat.checkSelfPermission(this, permission)
                    != PackageManager.PERMISSION_GRANTED) {
                allGranted = false;
                break;
            }
        }

        if (!allGranted) {
            ActivityCompat.requestPermissions(this, permissions, PERMISSION_CODE);
        }
    }

    // 🔐 Permission Result
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {

        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == PERMISSION_CODE) {

            for (int result : grantResults) {
                if (result != PackageManager.PERMISSION_GRANTED) {
                    Toast.makeText(this,
                            "Permissions required for safety features",
                            Toast.LENGTH_LONG).show();
                    return;
                }
            }

            Toast.makeText(this,
                    "All permissions granted",
                    Toast.LENGTH_SHORT).show();
        }
    }

    // 🎤 Voice Detection Result
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == VOICE_REQUEST_CODE && resultCode == RESULT_OK && data != null) {

            ArrayList<String> result =
                    data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);

            if (result != null && !result.isEmpty()) {

                String spokenText = result.get(0).toLowerCase();

                if (spokenText.contains("help")) {
                    SOSService.triggerSOS(MainActivity.this);
                }
            }
        }
    }
}