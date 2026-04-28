package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbbh implements zzazw {
    final /* synthetic */ zzbbk zza;

    public zzbbh(zzbbk zzbbkVar) {
        Objects.requireNonNull(zzbbkVar);
        this.zza = zzbbkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzazw
    public final void zza(boolean z3) {
        if (z3) {
            this.zza.zzl();
        } else {
            zzbbk.zzh(this.zza);
        }
    }
}
