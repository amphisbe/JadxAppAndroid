package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzhgr;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbc implements zzhgr {
    private final zzaz zza;

    private zzbc(zzaz zzazVar) {
        this.zza = zzazVar;
    }

    public static zzbc zza(zzaz zzazVar) {
        return new zzbc(zzazVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhhg, com.google.android.gms.internal.ads.zzhhf
    public final /* synthetic */ Object zzb() {
        return this.zza.zze();
    }
}
