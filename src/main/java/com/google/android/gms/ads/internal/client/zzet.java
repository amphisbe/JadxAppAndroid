package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.preload.PreloadCallback;
import com.google.android.gms.ads.preload.PreloadConfiguration;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzet extends zzcd {
    final /* synthetic */ PreloadCallback zza;

    public zzet(zzey zzeyVar, PreloadCallback preloadCallback) {
        this.zza = preloadCallback;
        Objects.requireNonNull(zzeyVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final void zze(zzfv zzfvVar) {
        PreloadConfiguration preloadConfigurationZzh = com.google.android.gms.ads.internal.util.client.zzf.zzh(zzfvVar);
        if (preloadConfigurationZzh != null) {
            this.zza.onAdsAvailable(preloadConfigurationZzh);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final void zzf(zzfv zzfvVar) {
        PreloadConfiguration preloadConfigurationZzh = com.google.android.gms.ads.internal.util.client.zzf.zzh(zzfvVar);
        if (preloadConfigurationZzh != null) {
            this.zza.onAdsExhausted(preloadConfigurationZzh);
        }
    }
}
