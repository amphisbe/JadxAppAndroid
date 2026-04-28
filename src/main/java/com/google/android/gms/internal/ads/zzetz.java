package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzetz implements zzeuc {
    private final zzgdy zza;
    private final Context zzb;

    public zzetz(zzgdy zzgdyVar, Context context) {
        this.zza = zzgdyVar;
        this.zzb = context;
    }

    public static /* synthetic */ zzety zzc(zzetz zzetzVar) {
        return new zzety(com.google.android.gms.ads.internal.util.zzad.zzb(zzetzVar.zzb, (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgr)));
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 37;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final j6.c zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzetx
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzetz.zzc(this.zza);
            }
        });
    }
}
