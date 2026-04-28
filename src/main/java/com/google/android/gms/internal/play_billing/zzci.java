package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public class zzci {
    public static int zzc(int i7, int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
        }
        if (i9 <= i7) {
            return i7;
        }
        int i10 = i7 + (i7 >> 1) + 1;
        if (i10 < i9) {
            int iHighestOneBit = Integer.highestOneBit(i9 - 1);
            i10 = iHighestOneBit + iHighestOneBit;
        }
        if (i10 < 0) {
            return Integer.MAX_VALUE;
        }
        return i10;
    }
}
