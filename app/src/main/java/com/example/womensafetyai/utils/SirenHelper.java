package com.example.womensafetyai.utils;

import android.content.Context;
import android.media.MediaPlayer;

import com.example.womensafetyai.R;

public class SirenHelper {

    private static MediaPlayer mediaPlayer;

    public static void startSiren(Context context) {

        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer.create(context, R.raw.police_siren);
            mediaPlayer.setLooping(true);
        }

        mediaPlayer.start();
    }

    public static void stopSiren() {

        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
    public static boolean isPlaying() {
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }
}