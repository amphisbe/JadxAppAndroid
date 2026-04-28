package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbl {
    public static final zzbl zza = new zzbi();

    static {
        String str = zzex.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
    }

    public final boolean equals(@Nullable Object obj) {
        int iZzh;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbl)) {
            return false;
        }
        zzbl zzblVar = (zzbl) obj;
        if (zzblVar.zzc() == zzc() && zzblVar.zzb() == zzb()) {
            zzbk zzbkVar = new zzbk();
            zzbj zzbjVar = new zzbj();
            zzbk zzbkVar2 = new zzbk();
            zzbj zzbjVar2 = new zzbj();
            for (int i7 = 0; i7 < zzc(); i7++) {
                if (!zze(i7, zzbkVar, 0L).equals(zzblVar.zze(i7, zzbkVar2, 0L))) {
                    return false;
                }
            }
            for (int i9 = 0; i9 < zzb(); i9++) {
                if (!zzd(i9, zzbjVar, true).equals(zzblVar.zzd(i9, zzbjVar2, true))) {
                    return false;
                }
            }
            int iZzg = zzg(true);
            if (iZzg == zzblVar.zzg(true) && (iZzh = zzh(true)) == zzblVar.zzh(true)) {
                while (iZzg != iZzh) {
                    int iZzj = zzj(iZzg, 0, true);
                    if (iZzj != zzblVar.zzj(iZzg, 0, true)) {
                        return false;
                    }
                    iZzg = iZzj;
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i7;
        zzbk zzbkVar = new zzbk();
        zzbj zzbjVar = new zzbj();
        int iZzc = zzc() + 217;
        int i9 = 0;
        while (true) {
            i7 = iZzc * 31;
            if (i9 >= zzc()) {
                break;
            }
            iZzc = i7 + zze(i9, zzbkVar, 0L).hashCode();
            i9++;
        }
        int iZzb = zzb() + i7;
        for (int i10 = 0; i10 < zzb(); i10++) {
            iZzb = (iZzb * 31) + zzd(i10, zzbjVar, true).hashCode();
        }
        int iZzg = zzg(true);
        while (iZzg != -1) {
            iZzb = (iZzb * 31) + iZzg;
            iZzg = zzj(iZzg, 0, true);
        }
        return iZzb;
    }

    public abstract int zza(Object obj);

    public abstract int zzb();

    public abstract int zzc();

    public abstract zzbj zzd(int i7, zzbj zzbjVar, boolean z3);

    public abstract zzbk zze(int i7, zzbk zzbkVar, long j);

    public abstract Object zzf(int i7);

    public int zzg(boolean z3) {
        return zzo() ? -1 : 0;
    }

    public int zzh(boolean z3) {
        if (zzo()) {
            return -1;
        }
        return zzc() - 1;
    }

    public final int zzi(int i7, zzbj zzbjVar, zzbk zzbkVar, int i9, boolean z3) {
        int i10 = zzd(i7, zzbjVar, false).zzc;
        if (zze(i10, zzbkVar, 0L).zzo != i7) {
            return i7 + 1;
        }
        int iZzj = zzj(i10, i9, z3);
        if (iZzj == -1) {
            return -1;
        }
        return zze(iZzj, zzbkVar, 0L).zzn;
    }

    public int zzj(int i7, int i9, boolean z3) {
        if (i9 == 0) {
            if (i7 == zzh(z3)) {
                return -1;
            }
            return i7 + 1;
        }
        if (i9 == 1) {
            return i7;
        }
        if (i9 == 2) {
            return i7 == zzh(z3) ? zzg(z3) : i7 + 1;
        }
        throw new IllegalStateException();
    }

    public int zzk(int i7, int i9, boolean z3) {
        if (i7 == zzg(false)) {
            return -1;
        }
        return i7 - 1;
    }

    public final Pair zzl(zzbk zzbkVar, zzbj zzbjVar, int i7, long j) {
        Pair pairZzm = zzm(zzbkVar, zzbjVar, i7, j, 0L);
        pairZzm.getClass();
        return pairZzm;
    }

    @Nullable
    public final Pair zzm(zzbk zzbkVar, zzbj zzbjVar, int i7, long j, long j9) {
        zzdd.zza(i7, 0, zzc());
        zze(i7, zzbkVar, j9);
        if (j == -9223372036854775807L) {
            long j10 = zzbkVar.zzl;
            j = 0;
        }
        int i9 = zzbkVar.zzn;
        zzd(i9, zzbjVar, false);
        while (i9 < zzbkVar.zzo) {
            long j11 = zzbjVar.zze;
            if (j == 0) {
                break;
            }
            int i10 = i9 + 1;
            long j12 = zzd(i10, zzbjVar, false).zze;
            if (j < 0) {
                break;
            }
            i9 = i10;
        }
        zzd(i9, zzbjVar, true);
        long j13 = zzbjVar.zze;
        long j14 = zzbjVar.zzd;
        if (j14 != -9223372036854775807L) {
            j = Math.min(j, j14 - 1);
        }
        long jMax = Math.max(0L, j);
        Object obj = zzbjVar.zzb;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public zzbj zzn(Object obj, zzbj zzbjVar) {
        return zzd(zza(obj), zzbjVar, true);
    }

    public final boolean zzo() {
        return zzc() == 0;
    }
}
