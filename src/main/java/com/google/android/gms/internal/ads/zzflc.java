package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzflc implements Runnable {
    final /* synthetic */ zzfld zza;

    public zzflc(zzfld zzfldVar) {
        Objects.requireNonNull(zzfldVar);
        this.zza = zzfldVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfld zzfldVar = this.zza;
        if (zzfldVar.zzp != null) {
            zzfldVar.zzp.zzj(zzfldVar.zzq.currentTimeMillis(), zzfldVar.zzr, zzfldVar.zze.zzd, zzfldVar.zzD());
        }
    }
}
