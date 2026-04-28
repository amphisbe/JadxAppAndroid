package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes.dex */
public class JEb {
    public static long ZAy(float f5, float f10) {
        return ((long) Float.floatToRawIntBits(f10)) | (((long) Float.floatToRawIntBits(f5)) << 32);
    }

    public static long ZAy(int i7, int i9) {
        return ZAy(i7, i9);
    }
}
