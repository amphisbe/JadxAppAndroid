package com.google.android.gms.common;

/* JADX INFO: loaded from: classes2.dex */
final class zzy {
    public static int zza(int i7) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i9 = 0; i9 < 6; i9++) {
            int i10 = iArr[i9];
            int i11 = i10 - 1;
            if (i10 == 0) {
                throw null;
            }
            if (i11 == i7) {
                return i10;
            }
        }
        return 1;
    }
}
