package com.google.android.gms.internal.ads;

import com.yy.mobile.rollingtextview.CharOrder;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
final class zzfux extends zzfuw {
    private final char zza;

    public zzfux(char c5) {
        this.zza = c5;
    }

    public final String toString() {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        int i7 = this.zza;
        for (int i9 = 0; i9 < 4; i9++) {
            cArr[5 - i9] = CharOrder.Hex.charAt(i7 & 15);
            i7 >>= 4;
        }
        return AbstractC4549a.g("CharMatcher.is('", String.copyValueOf(cArr), "')");
    }

    @Override // com.google.android.gms.internal.ads.zzfva
    public final boolean zzb(char c5) {
        return c5 == this.zza;
    }
}
