package com.google.android.gms.internal.ads;

import android.view.ViewGroup;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcoq implements zzhgr {
    private final zzcop zza;

    private zzcoq(zzcop zzcopVar) {
        this.zza = zzcopVar;
    }

    public static zzcoq zzc(zzcop zzcopVar) {
        return new zzcoq(zzcopVar);
    }

    @Nullable
    public final ViewGroup zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzhhg, com.google.android.gms.internal.ads.zzhhf
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zza();
    }
}
