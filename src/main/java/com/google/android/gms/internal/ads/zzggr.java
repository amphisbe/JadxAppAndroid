package com.google.android.gms.internal.ads;

import java.util.Objects;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzggr extends zzgga {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final zzggp zze;
    private final zzggo zzf;

    public /* synthetic */ zzggr(int i7, int i9, int i10, int i11, zzggp zzggpVar, zzggo zzggoVar, zzggq zzggqVar) {
        this.zza = i7;
        this.zzb = i9;
        this.zzc = i10;
        this.zzd = i11;
        this.zze = zzggpVar;
        this.zzf = zzggoVar;
    }

    public static zzggn zzf() {
        return new zzggn(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzggr)) {
            return false;
        }
        zzggr zzggrVar = (zzggr) obj;
        return zzggrVar.zza == this.zza && zzggrVar.zzb == this.zzb && zzggrVar.zzc == this.zzc && zzggrVar.zzd == this.zzd && zzggrVar.zze == this.zze && zzggrVar.zzf == this.zzf;
    }

    public final int hashCode() {
        return Objects.hash(zzggr.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd), this.zze, this.zzf);
    }

    public final String toString() {
        StringBuilder sbQ = Z1.a.q("AesCtrHmacAead Parameters (variant: ", String.valueOf(this.zze), ", hashType: ", String.valueOf(this.zzf), ", ");
        sbQ.append(this.zzc);
        sbQ.append("-byte IV, and ");
        sbQ.append(this.zzd);
        sbQ.append("-byte tags, and ");
        sbQ.append(this.zza);
        sbQ.append("-byte AES key, and ");
        return AbstractC3879d.p(sbQ, this.zzb, "-byte HMAC key)");
    }

    @Override // com.google.android.gms.internal.ads.zzgfm
    public final boolean zza() {
        return this.zze != zzggp.zzc;
    }

    public final int zzb() {
        return this.zza;
    }

    public final int zzc() {
        return this.zzb;
    }

    public final int zzd() {
        return this.zzc;
    }

    public final int zze() {
        return this.zzd;
    }

    public final zzggo zzg() {
        return this.zzf;
    }

    public final zzggp zzh() {
        return this.zze;
    }
}
