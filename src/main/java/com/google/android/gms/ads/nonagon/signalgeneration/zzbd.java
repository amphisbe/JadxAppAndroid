package com.google.android.gms.ads.nonagon.signalgeneration;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzhgr;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbd implements zzhgr {
    private final zzaz zza;

    private zzbd(zzaz zzazVar) {
        this.zza = zzazVar;
    }

    public static zzbd zza(zzaz zzazVar) {
        return new zzbd(zzazVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhhg, com.google.android.gms.internal.ads.zzhhf
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zzd();
    }
}
