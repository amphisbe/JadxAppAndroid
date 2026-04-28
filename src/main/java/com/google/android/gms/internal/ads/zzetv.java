package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzetv implements zzeuc {
    private final boolean zza;

    public zzetv(@Nullable zzezv zzezvVar) {
        this.zza = zzezvVar != null;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 36;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final j6.c zzb() {
        return zzgdn.zzh(new zzett(this.zza, null));
    }
}
