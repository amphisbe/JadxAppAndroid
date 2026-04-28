package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes.dex */
public enum CjQ {
    UNDEFINED(0),
    EXACTLY(1),
    AT_MOST(2);


    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final int f17241pc;

    CjQ(int i7) {
        this.f17241pc = i7;
    }

    public static CjQ ZAy(int i7) {
        if (i7 == 0) {
            return UNDEFINED;
        }
        if (i7 == 1) {
            return EXACTLY;
        }
        if (i7 == 2) {
            return AT_MOST;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i7)));
    }
}
