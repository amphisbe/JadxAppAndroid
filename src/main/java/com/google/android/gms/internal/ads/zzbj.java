package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbj {

    @Nullable
    public Object zza;

    @Nullable
    public Object zzb;
    public int zzc;
    public long zzd;
    public long zze;
    public boolean zzf;
    public zzb zzg = zzb.zza;

    static {
        String str = zzex.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbj.class.equals(obj.getClass())) {
            zzbj zzbjVar = (zzbj) obj;
            if (Objects.equals(this.zza, zzbjVar.zza) && Objects.equals(this.zzb, zzbjVar.zzb) && this.zzc == zzbjVar.zzc && this.zzd == zzbjVar.zzd && this.zzf == zzbjVar.zzf && Objects.equals(this.zzg, zzbjVar.zzg)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.zza;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.zzb;
        int iHashCode2 = ((((iHashCode + 217) * 31) + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.zzc;
        long j = this.zzd;
        return this.zzg.hashCode() + (((((iHashCode2 * 31) + ((int) (j ^ (j >>> 32)))) * 961) + (this.zzf ? 1 : 0)) * 31);
    }

    public final int zza(int i7) {
        return this.zzg.zza(i7).zzb;
    }

    public final int zzb() {
        int i7 = this.zzg.zzb;
        return 0;
    }

    public final int zzc(long j) {
        return -1;
    }

    public final int zzd(long j) {
        this.zzg.zzb(-1);
        return -1;
    }

    public final int zze(int i7) {
        return this.zzg.zza(i7).zza(-1);
    }

    public final long zzf(int i7, int i9) {
        zza zzaVarZza = this.zzg.zza(i7);
        if (zzaVarZza.zzb != -1) {
            return zzaVarZza.zzf[i9];
        }
        return -9223372036854775807L;
    }

    public final long zzg(int i7) {
        long j = this.zzg.zza(i7).zza;
        return 0L;
    }

    public final long zzh() {
        long j = this.zzg.zzc;
        return 0L;
    }

    public final zzbj zzi(@Nullable Object obj, @Nullable Object obj2, int i7, long j, long j9, zzb zzbVar, boolean z3) {
        this.zza = obj;
        this.zzb = obj2;
        this.zzc = i7;
        this.zzd = j;
        this.zze = 0L;
        this.zzg = zzbVar;
        this.zzf = z3;
        return this;
    }

    public final boolean zzj(int i7) {
        zzb();
        if (i7 != -1) {
            return false;
        }
        this.zzg.zzb(-1);
        return false;
    }

    public final boolean zzk(int i7) {
        boolean z3 = this.zzg.zza(i7).zzi;
        return false;
    }
}
