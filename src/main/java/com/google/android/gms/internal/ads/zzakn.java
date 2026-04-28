package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzakn {
    public static void zza(zzako zzakoVar, zzaks zzaksVar, zzdn zzdnVar) {
        for (int i7 = 0; i7 < zzakoVar.zza(); i7++) {
            long jZzb = zzakoVar.zzb(i7);
            List listZzc = zzakoVar.zzc(jZzb);
            if (!listZzc.isEmpty()) {
                if (i7 == zzakoVar.zza() - 1) {
                    throw new IllegalStateException();
                }
                long jZzb2 = zzakoVar.zzb(i7 + 1) - zzakoVar.zzb(i7);
                if (jZzb2 > 0) {
                    zzdnVar.zza(new zzakl(listZzc, jZzb, jZzb2));
                }
            }
        }
    }
}
