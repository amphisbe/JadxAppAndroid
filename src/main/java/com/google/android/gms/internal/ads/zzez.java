package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes2.dex */
public final class zzez {
    public final String zza;

    private zzez(int i7, int i9, String str) {
        this.zza = str;
    }

    @Nullable
    public static zzez zza(zzen zzenVar) {
        String str;
        zzenVar.zzM(2);
        int iZzm = zzenVar.zzm();
        int i7 = iZzm >> 1;
        int i9 = iZzm & 1;
        int iZzm2 = zzenVar.zzm() >> 3;
        if (i7 == 4 || i7 == 5 || i7 == 7 || i7 == 8) {
            str = "dvhe";
        } else if (i7 == 9) {
            str = "dvav";
        } else {
            if (i7 != 10) {
                return null;
            }
            str = "dav1";
        }
        int i10 = iZzm2 | (i9 << 5);
        StringBuilder sbB = AbstractC4428f.b(str);
        sbB.append(i7 < 10 ? ".0" : ".");
        sbB.append(i7);
        sbB.append(i10 < 10 ? ".0" : ".");
        sbB.append(i10);
        return new zzez(i7, i10, sbB.toString());
    }
}
