package com.ss.texturerender;

import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceManager {
    private static int mIsVRDevice = -1;

    public static boolean isVRDevice() {
        if (mIsVRDevice < 0) {
            mIsVRDevice = Build.MANUFACTURER.equalsIgnoreCase("Pico") ? 1 : 0;
        }
        return mIsVRDevice == 1;
    }
}
