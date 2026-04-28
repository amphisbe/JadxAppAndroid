package com.google.android.gms.ads.nonagon.signalgeneration;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzdes;
import com.google.android.gms.internal.ads.zzgdj;

/* JADX INFO: loaded from: classes2.dex */
final class zzaw implements zzgdj {
    final /* synthetic */ zzdes zza;

    public zzaw(zzdes zzdesVar) {
        this.zza = zzdesVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final void zza(Throwable th) {
        this.zza.zzb(th.getMessage());
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final /* synthetic */ void zzb(@Nullable Object obj) {
        this.zza.zza((zzbk) obj);
    }
}
