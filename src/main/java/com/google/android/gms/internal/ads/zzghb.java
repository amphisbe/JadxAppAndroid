package com.google.android.gms.internal.ads;

import java.util.Objects;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzghb extends zzgga {
    private final int zza;
    private final int zzb;
    private final int zzc = 16;
    private final zzggz zzd;

    public /* synthetic */ zzghb(int i7, int i9, int i10, zzggz zzggzVar, zzgha zzghaVar) {
        this.zza = i7;
        this.zzb = i9;
        this.zzd = zzggzVar;
    }

    public static zzggy zzd() {
        return new zzggy(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzghb)) {
            return false;
        }
        zzghb zzghbVar = (zzghb) obj;
        return zzghbVar.zza == this.zza && zzghbVar.zzb == this.zzb && zzghbVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzghb.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), 16, this.zzd);
    }

    public final String toString() {
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("AesEax Parameters (variant: ", String.valueOf(this.zzd), ", ");
        sbK.append(this.zzb);
        sbK.append("-byte IV, 16-byte tag, and ");
        return AbstractC3879d.p(sbK, this.zza, "-byte key)");
    }

    @Override // com.google.android.gms.internal.ads.zzgfm
    public final boolean zza() {
        return this.zzd != zzggz.zzc;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zza;
    }

    public final zzggz zze() {
        return this.zzd;
    }
}
