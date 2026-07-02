package com.example.womensafetyai.activities;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.womensafetyai.R;

public class FakeCallActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fake_call);

        // Start ringtone
        mediaPlayer = MediaPlayer.create(this, R.raw.ringtone);
        mediaPlayer.setLooping(true);
        mediaPlayer.start();

        Button btnAnswer = findViewById(R.id.btnAnswer);
        Button btnReject = findViewById(R.id.btnReject);

        btnAnswer.setOnClickListener(v -> stopCall());
        btnReject.setOnClickListener(v -> stopCall());
    }

    private void stopCall() {

        if (mediaPlayer != null) {

            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }

            mediaPlayer.release();
            mediaPlayer = null;
        }

        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopCall();
    }
}