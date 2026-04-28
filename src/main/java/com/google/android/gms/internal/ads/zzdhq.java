package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdhq implements zzhgr {
    private final zzhha zza;

    private zzdhq(zzdhp zzdhpVar, zzhha zzhhaVar) {
        this.zza = zzhhaVar;
    }

    public static zzdhq zza(zzdhp zzdhpVar, zzhha zzhhaVar) {
        return new zzdhq(zzdhpVar, zzhhaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhhg, com.google.android.gms.internal.ads.zzhhf
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzb() {
        return ((zzdhs) this.zza).zzb().zzc();
    }
}
