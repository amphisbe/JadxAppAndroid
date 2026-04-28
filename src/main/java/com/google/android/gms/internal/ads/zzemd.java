package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes2.dex */
public final class zzemd implements zzeuc {
    private final Clock zza;
    private final zzfcw zzb;

    public zzemd(Clock clock, zzfcw zzfcwVar) {
        this.zza = clock;
        this.zzb = zzfcwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 4;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final j6.c zzb() {
        return zzgdn.zzh(new zzeme(this.zzb, this.zza.currentTimeMillis()));
    }
}
