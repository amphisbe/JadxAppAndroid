package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcvl implements zzhgr {
    private final zzcvh zza;

    private zzcvl(zzcvh zzcvhVar) {
        this.zza = zzcvhVar;
    }

    public static zzcvl zzc(zzcvh zzcvhVar) {
        return new zzcvl(zzcvhVar);
    }

    @Nullable
    public final zzcuy zza() {
        return this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzhhg, com.google.android.gms.internal.ads.zzhhf
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zzd();
    }
}
