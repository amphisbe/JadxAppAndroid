package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzfpj;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzj implements zzfpj {
    final /* synthetic */ zzk zza;

    public zzj(zzk zzkVar) {
        Objects.requireNonNull(zzkVar);
        this.zza = zzkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfpj
    public final void zza(int i7, long j) {
        this.zza.zzj.zzd(i7, System.currentTimeMillis() - j);
    }

    @Override // com.google.android.gms.internal.ads.zzfpj
    public final void zzb(int i7, long j, String str) {
        this.zza.zzj.zze(i7, System.currentTimeMillis() - j, str);
    }
}
