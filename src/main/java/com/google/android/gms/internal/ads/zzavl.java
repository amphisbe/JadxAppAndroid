package com.google.android.gms.internal.ads;

import com.ss.ttvideoengine.DataLoaderHelper;

/* JADX INFO: loaded from: classes2.dex */
final class zzavl implements Runnable {
    final /* synthetic */ zzavm zza;

    public zzavl(zzavm zzavmVar) {
        this.zza = zzavmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzavm zzavmVar = this.zza;
        synchronized (zzavmVar.zzo) {
            if (zzavmVar.zzp) {
                return;
            }
            zzavmVar.zzp = true;
            try {
                zzavm.zzj(zzavmVar);
            } catch (Exception e2) {
                this.zza.zzh.zzc(DataLoaderHelper.DATALOADER_KEY_INT_OPTIMIZE_RANGE, -1L, e2);
            }
            zzavm zzavmVar2 = this.zza;
            synchronized (zzavmVar2.zzo) {
                zzavmVar2.zzp = false;
            }
        }
    }
}
