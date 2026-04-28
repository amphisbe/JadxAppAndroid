package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzezh implements zzezr {
    private final zzezr zza;

    @Nullable
    private zzcve zzb;

    public zzezh(zzezr zzezrVar) {
        this.zza = zzezrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzezr
    @Nullable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized zzcve zzd() {
        return this.zzb;
    }

    public final synchronized j6.c zzb(zzezs zzezsVar, zzezq zzezqVar, @Nullable zzcve zzcveVar) {
        zzbvq zzbvqVar;
        this.zzb = zzcveVar;
        if (zzcveVar == null || (zzbvqVar = zzezsVar.zza) == null) {
            return ((zzezg) this.zza).zzb(zzezsVar, zzezqVar, zzcveVar);
        }
        zzcse zzcseVarZzb = zzcveVar.zzb();
        return zzcseVarZzb.zzh(zzcseVarZzb.zzj(zzgdn.zzh(zzbvqVar)));
    }

    @Override // com.google.android.gms.internal.ads.zzezr
    public final /* bridge */ /* synthetic */ j6.c zzc(zzezs zzezsVar, zzezq zzezqVar, @Nullable Object obj) {
        return zzb(zzezsVar, zzezqVar, null);
    }
}
