package com.itsoeh.zlabimael.tap4amenu;

import android.content.Context;
import android.media.MediaPlayer;

public class SoundManager {
    private static MediaPlayer mediaPlayer;

    public static void playClick(Context context) {
        try {
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            mediaPlayer = MediaPlayer.create(context, R.raw.btn_click);
            mediaPlayer.setOnCompletionListener(mp -> mp.release());
            mediaPlayer.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}