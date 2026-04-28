package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdiq {

    @Nullable
    private zzbgm zza;

    public zzdiq(zzdib zzdibVar) {
        this.zza = zzdibVar;
    }

    @Nullable
    public final synchronized zzbgm zza() {
        return this.zza;
    }

    public final synchronized void zzb(@Nullable zzbgm zzbgmVar) {
        this.zza = zzbgmVar;
    }
}
