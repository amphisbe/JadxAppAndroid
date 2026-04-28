package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaen {
    public int zza;

    @Nullable
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;

    public zzaen() {
    }

    public final boolean zza(int i7) {
        int i9;
        int i10;
        int i11;
        int i12;
        if (!zzaeo.zzm(i7) || (i9 = (i7 >>> 19) & 3) == 1 || (i10 = (i7 >>> 17) & 3) == 0 || (i11 = (i7 >>> 12) & 15) == 0 || i11 == 15 || (i12 = (i7 >>> 10) & 3) == 3) {
            return false;
        }
        int i13 = i11 - 1;
        this.zza = i9;
        this.zzb = zzaeo.zza[3 - i10];
        int i14 = zzaeo.zzb[i12];
        this.zzd = i14;
        if (i9 == 2) {
            i14 /= 2;
            this.zzd = i14;
        } else if (i9 == 0) {
            i14 /= 4;
            this.zzd = i14;
        }
        int i15 = (i7 >>> 9) & 1;
        this.zzg = zzaeo.zzl(i9, i10);
        if (i10 == 3) {
            int i16 = i9 == 3 ? zzaeo.zzc[i13] : zzaeo.zzd[i13];
            this.zzf = i16;
            this.zzc = (((i16 * 12) / i14) + i15) * 4;
        } else {
            if (i9 == 3) {
                int i17 = i10 == 2 ? zzaeo.zze[i13] : zzaeo.zzf[i13];
                this.zzf = i17;
                this.zzc = Z1.a.A(i17, 144, i14, i15);
            } else {
                int i18 = zzaeo.zzg[i13];
                this.zzf = i18;
                this.zzc = Z1.a.A(i10 == 1 ? 72 : 144, i18, i14, i15);
            }
        }
        this.zze = ((i7 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }

    public zzaen(zzaen zzaenVar) {
        this.zza = zzaenVar.zza;
        this.zzb = zzaenVar.zzb;
        this.zzc = zzaenVar.zzc;
        this.zzd = zzaenVar.zzd;
        this.zze = zzaenVar.zze;
        this.zzf = zzaenVar.zzf;
        this.zzg = zzaenVar.zzg;
    }
}
