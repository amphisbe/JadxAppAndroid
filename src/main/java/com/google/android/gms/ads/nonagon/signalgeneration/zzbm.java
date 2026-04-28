package com.google.android.gms.ads.nonagon.signalgeneration;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzdep;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbm implements zzdep {
    private final zzb zza;
    private final int zzb;

    @Nullable
    private final String zzc;

    public zzbm(zzb zzbVar, int i7, @Nullable String str) {
        this.zza = zzbVar;
        this.zzb = i7;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzdep
    public final void zze(@Nullable final zzbk zzbkVar) {
        if (zzbkVar == null || this.zzb != 2 || TextUtils.isEmpty(this.zzc)) {
            return;
        }
        com.google.android.gms.ads.internal.util.zzs.zzh(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzbl
            @Override // java.lang.Runnable
            public final void run() {
                zzbm zzbmVar = this.zza;
                zzbmVar.zza.zzd(zzbmVar.zzc, zzbkVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdep
    public final void zzf(@Nullable String str) {
    }
}
