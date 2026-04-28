package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzht extends zzbl {
    private final int zzb;
    private final zzxc zzc;

    public zzht(boolean z3, zzxc zzxcVar) {
        this.zzc = zzxcVar;
        this.zzb = zzxcVar.zzc();
    }

    private final int zzw(int i7, boolean z3) {
        if (z3) {
            return this.zzc.zzd(i7);
        }
        if (i7 >= this.zzb - 1) {
            return -1;
        }
        return i7 + 1;
    }

    private final int zzx(int i7, boolean z3) {
        if (z3) {
            return this.zzc.zze(i7);
        }
        if (i7 <= 0) {
            return -1;
        }
        return i7 - 1;
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final int zza(Object obj) {
        int iZza;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            int iZzp = zzp(obj2);
            if (iZzp != -1 && (iZza = zzu(iZzp).zza(obj3)) != -1) {
                return zzs(iZzp) + iZza;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final zzbj zzd(int i7, zzbj zzbjVar, boolean z3) {
        int iZzq = zzq(i7);
        int iZzt = zzt(iZzq);
        zzu(iZzq).zzd(i7 - zzs(iZzq), zzbjVar, z3);
        zzbjVar.zzc += iZzt;
        if (z3) {
            Object objZzv = zzv(iZzq);
            Object obj = zzbjVar.zzb;
            obj.getClass();
            zzbjVar.zzb = Pair.create(objZzv, obj);
        }
        return zzbjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final zzbk zze(int i7, zzbk zzbkVar, long j) {
        int iZzr = zzr(i7);
        int iZzt = zzt(iZzr);
        int iZzs = zzs(iZzr);
        zzu(iZzr).zze(i7 - iZzt, zzbkVar, j);
        Object objZzv = zzv(iZzr);
        if (!zzbk.zza.equals(zzbkVar.zzb)) {
            objZzv = Pair.create(objZzv, zzbkVar.zzb);
        }
        zzbkVar.zzb = objZzv;
        zzbkVar.zzn += iZzs;
        zzbkVar.zzo += iZzs;
        return zzbkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final Object zzf(int i7) {
        int iZzq = zzq(i7);
        return Pair.create(zzv(iZzq), zzu(iZzq).zzf(i7 - zzs(iZzq)));
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final int zzg(boolean z3) {
        if (this.zzb != 0) {
            int iZza = z3 ? this.zzc.zza() : 0;
            while (zzu(iZza).zzo()) {
                iZza = zzw(iZza, z3);
                if (iZza == -1) {
                }
            }
            return zzu(iZza).zzg(z3) + zzt(iZza);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final int zzh(boolean z3) {
        int i7 = this.zzb;
        if (i7 != 0) {
            int iZzb = z3 ? this.zzc.zzb() : i7 - 1;
            while (zzu(iZzb).zzo()) {
                iZzb = zzx(iZzb, z3);
                if (iZzb == -1) {
                }
            }
            return zzu(iZzb).zzh(z3) + zzt(iZzb);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final int zzj(int i7, int i9, boolean z3) {
        int iZzr = zzr(i7);
        int iZzt = zzt(iZzr);
        int iZzj = zzu(iZzr).zzj(i7 - iZzt, i9 == 2 ? 0 : i9, z3);
        if (iZzj != -1) {
            return iZzt + iZzj;
        }
        int iZzw = zzw(iZzr, z3);
        while (iZzw != -1 && zzu(iZzw).zzo()) {
            iZzw = zzw(iZzw, z3);
        }
        if (iZzw != -1) {
            return zzu(iZzw).zzg(z3) + zzt(iZzw);
        }
        if (i9 == 2) {
            return zzg(z3);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final int zzk(int i7, int i9, boolean z3) {
        int iZzr = zzr(i7);
        int iZzt = zzt(iZzr);
        int iZzk = zzu(iZzr).zzk(i7 - iZzt, 0, false);
        if (iZzk != -1) {
            return iZzt + iZzk;
        }
        int iZzx = zzx(iZzr, false);
        while (iZzx != -1 && zzu(iZzx).zzo()) {
            iZzx = zzx(iZzx, false);
        }
        if (iZzx == -1) {
            return -1;
        }
        return zzu(iZzx).zzh(false) + zzt(iZzx);
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final zzbj zzn(Object obj, zzbj zzbjVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iZzp = zzp(obj2);
        int iZzt = zzt(iZzp);
        zzu(iZzp).zzn(obj3, zzbjVar);
        zzbjVar.zzc += iZzt;
        zzbjVar.zzb = obj;
        return zzbjVar;
    }

    public abstract int zzp(Object obj);

    public abstract int zzq(int i7);

    public abstract int zzr(int i7);

    public abstract int zzs(int i7);

    public abstract int zzt(int i7);

    public abstract zzbl zzu(int i7);

    public abstract Object zzv(int i7);
}
