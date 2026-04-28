package com.bytedance.sdk.openadsdk.VN;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Base64;
import com.kuaishou.weapon.p0.g;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    public static int CjQ = 2;
    public static int HFI = 0;
    public static int JEb = 4;
    protected static int JXf = 1;
    public static int QgL = 32;
    protected static String ZAy = "images";
    public static int cMH = 8;
    protected static String ed = null;
    public static int par = 16;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected static int f18339pc = 30;
    public static int qQ = 1;
    protected static long ys = 15360;

    public static boolean ZAy(Context context, String str) {
        return false;
    }

    public static boolean ed(Context context, String str) {
        return context.checkSelfPermission(str) == 0;
    }

    public static Bitmap ZAy(String str) {
        byte[] bArrDecode = Base64.decode(str, 2);
        return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
    }

    public static float ed(Context context) {
        if (context == null) {
            return 0.0f;
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static boolean ZAy(Context context, int i7) {
        boolean zZAy;
        boolean zZAy2;
        if (HFI == 0) {
            if (Build.VERSION.SDK_INT >= 33) {
                zZAy = ZAy(context, "android.permission.READ_MEDIA_IMAGES");
                zZAy2 = true;
            } else {
                zZAy = ZAy(context, g.f21398i);
                zZAy2 = ZAy(context, g.j);
            }
            boolean zZAy3 = ZAy(context, "android.permission.CAMERA");
            boolean zZAy4 = ZAy(context, "android.permission.RECORD_AUDIO");
            PackageManager packageManager = context.getPackageManager();
            if (zZAy && zZAy2) {
                HFI |= qQ;
            }
            if (zZAy3 && packageManager.hasSystemFeature("android.hardware.camera")) {
                HFI |= CjQ;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.gyroscope")) {
                HFI |= JEb;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.accelerometer")) {
                HFI |= cMH;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.compass")) {
                HFI |= par;
            }
            if (zZAy4 && packageManager.hasSystemFeature("android.hardware.microphone")) {
                HFI |= QgL;
            }
        }
        return (HFI & i7) != 0;
    }

    public static boolean ZAy(Context context) {
        boolean z3;
        boolean z7;
        if (Build.VERSION.SDK_INT >= 33) {
            z3 = context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0;
        } else {
            z3 = context.checkSelfPermission(g.f21398i) == 0;
            if (context.checkSelfPermission(g.j) != 0) {
                z7 = false;
            }
            return !z7 && z3;
        }
        z7 = true;
        if (z7) {
        }
    }
}
