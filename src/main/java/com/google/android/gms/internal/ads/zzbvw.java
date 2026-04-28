package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbvw {
    public final long zza;
    public final zzbvu zzb;

    public zzbvw(zzbvx zzbvxVar, zzbvu zzbvuVar) {
        Objects.requireNonNull(zzbvxVar);
        this.zza = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
        this.zzb = zzbvuVar;
    }
}
