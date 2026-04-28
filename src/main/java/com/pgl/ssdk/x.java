package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.camera2.CameraManager;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: classes3.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f30730a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f30731b = -1;

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            x.f30731b = x.b(z.b());
            SharedPreferences sharedPreferencesA = x0.a(z.b());
            if (sharedPreferencesA != null) {
                sharedPreferencesA.edit().putInt("camera_count", x.f30731b).apply();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(Context context) {
        int i7 = f30731b;
        if (i7 != -1) {
            return i7;
        }
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        if (cameraManager != null) {
            try {
                f30731b = cameraManager.getCameraIdList().length;
            } catch (Throwable unused) {
                f30731b = -1;
            }
        } else {
            f30731b = -2;
        }
        return f30731b;
    }

    public static int c(Context context) {
        TelephonyManager telephonyManager;
        if (f30730a == -1 && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            f30730a = telephonyManager.getSimState();
        }
        return f30730a;
    }

    public static int a() {
        int i7;
        int i9 = f30731b;
        if (i9 != -1) {
            return i9;
        }
        SharedPreferences sharedPreferencesA = x0.a(z.b());
        if (sharedPreferencesA == null || (i7 = sharedPreferencesA.getInt("camera_count", -1)) == -1) {
            r0.b(new a());
            return -1;
        }
        f30731b = i7;
        return i7;
    }
}
