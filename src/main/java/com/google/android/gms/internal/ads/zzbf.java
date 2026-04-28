package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbf {

    @Nullable
    public final Object zza;
    public final int zzb;

    @Nullable
    public final zzap zzc;

    @Nullable
    public final Object zzd;
    public final int zze;
    public final long zzf;
    public final long zzg;
    public final int zzh;
    public final int zzi;

    static {
        String str = zzex.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
    }

    public zzbf(@Nullable Object obj, int i7, @Nullable zzap zzapVar, @Nullable Object obj2, int i9, long j, long j9, int i10, int i11) {
        this.zza = obj;
        this.zzb = i7;
        this.zzc = zzapVar;
        this.zzd = obj2;
        this.zze = i9;
        this.zzf = j;
        this.zzg = j9;
        this.zzh = i10;
        this.zzi = i11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbf.class == obj.getClass()) {
            zzbf zzbfVar = (zzbf) obj;
            if (this.zzb == zzbfVar.zzb && this.zze == zzbfVar.zze && this.zzf == zzbfVar.zzf && this.zzg == zzbfVar.zzg && this.zzh == zzbfVar.zzh && this.zzi == zzbfVar.zzi && Objects.equals(this.zzc, zzbfVar.zzc) && Objects.equals(this.zza, zzbfVar.zza) && Objects.equals(this.zzd, zzbfVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, Integer.valueOf(this.zzb), this.zzc, this.zzd, Integer.valueOf(this.zze), Long.valueOf(this.zzf), Long.valueOf(this.zzg), Integer.valueOf(this.zzh), Integer.valueOf(this.zzi));
    }

    public final String toString() {
        String str = "mediaItem=" + this.zzb + ", period=" + this.zze + ", pos=" + this.zzf;
        int i7 = this.zzh;
        if (i7 == -1) {
            return str;
        }
        return str + ", contentPos=" + this.zzg + ", adGroup=" + i7 + ", ad=" + this.zzi;
    }
}
