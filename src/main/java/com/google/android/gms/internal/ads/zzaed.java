package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaed {
    @Nullable
    public static zzav zza(zzadw zzadwVar, boolean z3) throws Throwable {
        zzav zzavVarZza = new zzael().zza(zzadwVar, z3 ? null : zzahe.zza);
        if (zzavVarZza == null || zzavVarZza.zza() == 0) {
            return null;
        }
        return zzavVarZza;
    }

    public static zzaef zzb(zzen zzenVar) {
        zzenVar.zzM(1);
        int iZzo = zzenVar.zzo();
        long jZzc = zzenVar.zzc();
        long j = iZzo;
        int i7 = iZzo / 18;
        long[] jArrCopyOf = new long[i7];
        long[] jArrCopyOf2 = new long[i7];
        int i9 = 0;
        while (true) {
            if (i9 >= i7) {
                break;
            }
            long jZzt = zzenVar.zzt();
            if (jZzt == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i9);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i9);
                break;
            }
            jArrCopyOf[i9] = jZzt;
            jArrCopyOf2[i9] = zzenVar.zzt();
            zzenVar.zzM(2);
            i9++;
        }
        zzenVar.zzM((int) ((jZzc + j) - ((long) zzenVar.zzc())));
        return new zzaef(jArrCopyOf, jArrCopyOf2);
    }
}
