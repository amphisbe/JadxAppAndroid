package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class zzgda extends zzgcn {
    private zzgcz zza;

    public zzgda(zzfyl zzfylVar, boolean z3, Executor executor, Callable callable) {
        super(zzfylVar, z3, false);
        this.zza = new zzgcy(this, callable, executor);
        zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzgcn
    public final void zzA(int i7) {
        super.zzA(i7);
        if (i7 == 1) {
            this.zza = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    public final void zzk() {
        zzgcz zzgczVar = this.zza;
        if (zzgczVar != null) {
            zzgczVar.zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgcn
    public final void zzx(int i7, Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzgcn
    public final void zzy() {
        zzgcz zzgczVar = this.zza;
        if (zzgczVar != null) {
            zzgczVar.zzf();
        }
    }
}
