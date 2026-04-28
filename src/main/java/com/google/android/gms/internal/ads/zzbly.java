package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbly implements zzgcu {
    final /* synthetic */ zzblq zza;

    public zzbly(zzbmc zzbmcVar, zzblq zzblqVar) {
        this.zza = zzblqVar;
        Objects.requireNonNull(zzbmcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final /* bridge */ /* synthetic */ j6.c zza(Object obj) throws Exception {
        zzcak zzcakVar = new zzcak();
        ((zzblw) obj).zze(this.zza, new zzblx(this, zzcakVar));
        return zzcakVar;
    }
}
