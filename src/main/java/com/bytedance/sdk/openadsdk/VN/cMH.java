package com.bytedance.sdk.openadsdk.VN;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.os.Vibrator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class cMH {
    public static WeakReference<ZAy> ZAy;
    protected static final float[] ed = new float[3];
    protected static final float[] JXf = new float[3];

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected static final float[] f18336pc = new float[9];
    protected static final float[] ys = new float[3];

    public static void JXf(Context context, SensorEventListener sensorEventListener, int i7) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            WeakReference<ZAy> weakReference = ZAy;
            if (weakReference != null) {
                weakReference.get();
            }
        } catch (Throwable th) {
            qQ.ZAy("SensorHub", "startListenLinearAcceleration error", th);
        }
    }

    public static void ZAy(Context context, SensorEventListener sensorEventListener) {
    }

    public static void ed(Context context, SensorEventListener sensorEventListener, int i7) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            WeakReference<ZAy> weakReference = ZAy;
            if (weakReference != null) {
                weakReference.get();
            }
        } catch (Throwable th) {
            qQ.ZAy("SensorHub", "startListenGyroscope error", th);
        }
    }

    public static void pc(Context context, SensorEventListener sensorEventListener, int i7) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            WeakReference<ZAy> weakReference = ZAy;
            if (weakReference != null) {
                weakReference.get();
            }
        } catch (Throwable th) {
            qQ.ZAy("SensorHub", "startListenRotationVector err", th);
        }
    }

    public static void ZAy(ZAy zAy) {
        ZAy = new WeakReference<>(zAy);
    }

    public static void ZAy(Context context, SensorEventListener sensorEventListener, int i7) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            WeakReference<ZAy> weakReference = ZAy;
            if (weakReference != null) {
                weakReference.get();
            }
        } catch (Throwable th) {
            qQ.ZAy("SensorHub", "startListenAccelerometer error", th);
        }
    }

    public static void ZAy(Context context, long j) {
        if (context == null) {
            return;
        }
        ((Vibrator) context.getSystemService("vibrator")).vibrate(j);
    }
}
