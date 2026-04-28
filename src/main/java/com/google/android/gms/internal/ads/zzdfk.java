package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdfk implements zzhgr {
    private final zzdff zza;

    private zzdfk(zzdff zzdffVar) {
        this.zza = zzdffVar;
    }

    public static zzdfk zzc(zzdff zzdffVar) {
        return new zzdfk(zzdffVar);
    }

    @Nullable
    public final View zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzhhg, com.google.android.gms.internal.ads.zzhhf
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zza();
    }
}
