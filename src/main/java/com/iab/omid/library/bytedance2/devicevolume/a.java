package com.iab.omid.library.bytedance2.devicevolume;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    public float a(int i7, int i9) {
        if (i9 <= 0 || i7 <= 0) {
            return 0.0f;
        }
        float f5 = i7 / i9;
        if (f5 > 1.0f) {
            return 1.0f;
        }
        return f5;
    }
}
