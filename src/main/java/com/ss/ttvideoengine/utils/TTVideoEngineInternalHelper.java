package com.ss.ttvideoengine.utils;

import android.content.Context;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes4.dex */
public class TTVideoEngineInternalHelper {
    public static float getVolume(Context context) {
        if (context == null) {
            return 0.0f;
        }
        int i7 = 0;
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            int streamVolume = audioManager != null ? audioManager.getStreamVolume(3) : 0;
            if (streamVolume >= 0) {
                i7 = streamVolume;
            }
        } catch (Exception unused) {
        }
        return i7;
    }
}
