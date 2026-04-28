package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeng implements zzeub {

    @Nullable
    private final String zza;
    private final boolean zzb;

    public zzeng(@Nullable String str, boolean z3) {
        this.zza = str;
        this.zzb = z3;
    }

    @Override // com.google.android.gms.internal.ads.zzeub
    public final /* synthetic */ void zza(Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzeub
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        String str = this.zza;
        zzcva zzcvaVar = (zzcva) obj;
        if (str != null) {
            Bundle bundleZza = zzfdk.zza(zzcvaVar.zza, "pii");
            bundleZza.putString("afai", str);
            bundleZza.putBoolean("is_afai_lat", this.zzb);
        }
    }
}
