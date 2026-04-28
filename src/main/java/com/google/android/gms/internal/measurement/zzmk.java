package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzmk<T, B> {
    private static volatile int zza = 100;

    public abstract int zza(T t10);

    public abstract B zza();

    public abstract T zza(T t10, T t11);

    public abstract void zza(B b8, int i7, int i9);

    public abstract void zza(B b8, int i7, long j);

    public abstract void zza(B b8, int i7, zzik zzikVar);

    public abstract void zza(B b8, int i7, T t10);

    public abstract void zza(T t10, zznb zznbVar) throws IOException;

    public abstract boolean zza(zzlr zzlrVar);

    public final boolean zza(B b8, zzlr zzlrVar, int i7) throws IOException {
        int iZzd = zzlrVar.zzd();
        int i9 = iZzd >>> 3;
        int i10 = iZzd & 7;
        if (i10 == 0) {
            zzb(b8, i9, zzlrVar.zzl());
            return true;
        }
        if (i10 == 1) {
            zza(b8, i9, zzlrVar.zzk());
            return true;
        }
        if (i10 == 2) {
            zza((Object) b8, i9, zzlrVar.zzp());
            return true;
        }
        if (i10 != 3) {
            if (i10 == 4) {
                return false;
            }
            if (i10 != 5) {
                throw zzkb.zza();
            }
            zza((Object) b8, i9, zzlrVar.zzf());
            return true;
        }
        B bZza = zza();
        int i11 = 4 | (i9 << 3);
        int i12 = i7 + 1;
        if (i12 >= zza) {
            throw zzkb.zzh();
        }
        while (zzlrVar.zzc() != Integer.MAX_VALUE && zza(bZza, zzlrVar, i12)) {
        }
        if (i11 != zzlrVar.zzd()) {
            throw zzkb.zzb();
        }
        zza(b8, i9, zze(bZza));
        return true;
    }

    public abstract int zzb(T t10);

    public abstract void zzb(B b8, int i7, long j);

    public abstract void zzb(T t10, zznb zznbVar) throws IOException;

    public abstract void zzb(Object obj, B b8);

    public abstract B zzc(Object obj);

    public abstract void zzc(Object obj, T t10);

    public abstract T zzd(Object obj);

    public abstract T zze(B b8);

    public abstract void zzf(Object obj);
}
