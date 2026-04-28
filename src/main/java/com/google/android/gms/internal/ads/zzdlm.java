package com.google.android.gms.internal.ads;

import com.applovin.impl.N;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzdlm implements zzgdj {
    final /* synthetic */ zzdrr zza;
    final /* synthetic */ zzdln zzb;

    public zzdlm(zzdln zzdlnVar, zzdrr zzdrrVar) {
        this.zza = zzdrrVar;
        Objects.requireNonNull(zzdlnVar);
        this.zzb = zzdlnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final void zza(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final void zzb(Object obj) {
        N.s(this.zzb.zzd.zza(), this.zza.zza());
    }
}
