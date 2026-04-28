package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzhbx {
    private static volatile int zza = 100;

    public abstract Object zza(Object obj);

    public abstract Object zzb();

    public abstract Object zzc(Object obj);

    public abstract void zzd(Object obj, int i7, int i9);

    public abstract void zze(Object obj, int i7, long j);

    public abstract void zzf(Object obj, int i7, Object obj2);

    public abstract void zzg(Object obj, int i7, zzgxz zzgxzVar);

    public abstract void zzh(Object obj, int i7, long j);

    public abstract void zzi(Object obj);

    public abstract void zzj(Object obj, Object obj2);

    public final boolean zzk(Object obj, zzhbf zzhbfVar, int i7) throws IOException {
        int iZzd = zzhbfVar.zzd();
        int i9 = iZzd >>> 3;
        int i10 = iZzd & 7;
        if (i10 == 0) {
            zzh(obj, i9, zzhbfVar.zzl());
            return true;
        }
        if (i10 == 1) {
            zze(obj, i9, zzhbfVar.zzk());
            return true;
        }
        if (i10 == 2) {
            zzg(obj, i9, zzhbfVar.zzp());
            return true;
        }
        if (i10 != 3) {
            if (i10 == 4) {
                if (i7 != 0) {
                    return false;
                }
                throw new zzgzw("Protocol message end-group tag did not match expected tag.");
            }
            if (i10 != 5) {
                throw new zzgzv("Protocol message tag had invalid wire type.");
            }
            zzd(obj, i9, zzhbfVar.zzf());
            return true;
        }
        Object objZzb = zzb();
        int i11 = i9 << 3;
        int i12 = i7 + 1;
        if (i12 >= zza) {
            throw new zzgzw("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (zzhbfVar.zzc() != Integer.MAX_VALUE && zzk(objZzb, zzhbfVar, i12)) {
        }
        if ((i11 | 4) != zzhbfVar.zzd()) {
            throw new zzgzw("Protocol message end-group tag did not match expected tag.");
        }
        zzf(obj, i9, zzc(objZzb));
        return true;
    }
}
