package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcmg implements zzcwt {
    private final zzfdu zza;

    public zzcmg(zzfdu zzfduVar) {
        this.zza = zzfduVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcwt
    public final void zzdj(@Nullable Context context) {
        try {
            this.zza.zzg();
        } catch (zzfdd e2) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Cannot invoke onDestroy for the mediation adapter.", e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwt
    public final void zzdl(@Nullable Context context) {
        try {
            this.zza.zzt();
        } catch (zzfdd e2) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Cannot invoke onPause for the mediation adapter.", e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwt
    public final void zzdm(@Nullable Context context) {
        try {
            zzfdu zzfduVar = this.zza;
            zzfduVar.zzu();
            if (context != null) {
                zzfduVar.zzs(context);
            }
        } catch (zzfdd e2) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Cannot invoke onResume for the mediation adapter.", e2);
        }
    }
}
