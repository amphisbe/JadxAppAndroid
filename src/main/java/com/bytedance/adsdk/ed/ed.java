package com.bytedance.adsdk.ed;

/* JADX INFO: loaded from: classes.dex */
class ed {
    static final int[] ZAy = new int[0];
    static final long[] ed = new long[0];
    static final Object[] JXf = new Object[0];

    public static int ZAy(int[] iArr, int i7, int i9) {
        int i10 = i7 - 1;
        int i11 = 0;
        while (i11 <= i10) {
            int i12 = (i11 + i10) >>> 1;
            int i13 = iArr[i12];
            if (i13 < i9) {
                i11 = i12 + 1;
            } else {
                if (i13 <= i9) {
                    return i12;
                }
                i10 = i12 - 1;
            }
        }
        return ~i11;
    }
}
