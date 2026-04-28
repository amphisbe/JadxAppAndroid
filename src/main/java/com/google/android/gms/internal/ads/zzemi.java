package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzemi implements zzeub {

    @Nullable
    private final String zza;

    public zzemi(@Nullable String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzeub
    public final /* synthetic */ void zza(Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzeub
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        String str = this.zza;
        zzcva zzcvaVar = (zzcva) obj;
        if (str != null) {
            zzcvaVar.zza.putString("arek", str);
        }
    }
}
