package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdpr implements zzcwt {

    @Nullable
    private final zzcfg zza;

    public zzdpr(@Nullable zzcfg zzcfgVar) {
        this.zza = zzcfgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcwt
    public final void zzdj(@Nullable Context context) {
        zzcfg zzcfgVar = this.zza;
        if (zzcfgVar != null) {
            zzcfgVar.destroy();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwt
    public final void zzdl(@Nullable Context context) {
        zzcfg zzcfgVar = this.zza;
        if (zzcfgVar != null) {
            zzcfgVar.onPause();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwt
    public final void zzdm(@Nullable Context context) {
        zzcfg zzcfgVar = this.zza;
        if (zzcfgVar != null) {
            zzcfgVar.onResume();
        }
    }
}
