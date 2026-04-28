package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzezg implements zzezr {

    @Nullable
    private zzcve zza;

    @Override // com.google.android.gms.internal.ads.zzezr
    @Nullable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized zzcve zzd() {
        return this.zza;
    }

    public final synchronized j6.c zzb(zzezs zzezsVar, zzezq zzezqVar, @Nullable zzcve zzcveVar) {
        zzcse zzcseVarZzb;
        try {
            if (zzcveVar != null) {
                this.zza = zzcveVar;
            } else {
                this.zza = (zzcve) zzezqVar.zza(zzezsVar.zzb).zzh();
            }
            zzcseVarZzb = this.zza.zzb();
        } catch (Throwable th) {
            throw th;
        }
        return zzcseVarZzb.zzh(zzcseVarZzb.zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzezr
    public final /* bridge */ /* synthetic */ j6.c zzc(zzezs zzezsVar, zzezq zzezqVar, @Nullable Object obj) {
        return zzb(zzezsVar, zzezqVar, null);
    }
}
