package com.google.android.gms.internal.ads;

import com.kuaishou.weapon.p0.t;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcoa {
    private final zzdsj zza;
    private final zzfcn zzb;

    public zzcoa(zzdsj zzdsjVar, zzfcn zzfcnVar) {
        this.zza = zzdsjVar;
        this.zzb = zzfcnVar;
    }

    public final void zza(long j, int i7) {
        zzdsi zzdsiVarZza = this.zza.zza();
        zzdsiVarZza.zzd(this.zzb.zzb.zzb);
        zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, "ad_closed");
        zzdsiVarZza.zzb("show_time", String.valueOf(j));
        zzdsiVarZza.zzb("ad_format", "app_open_ad");
        int i9 = i7 - 1;
        zzdsiVarZza.zzb("acr", i9 != 0 ? i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? t.f21492i : "ac" : "cb" : "cc" : "bb" : "h");
        zzdsiVarZza.zzj();
    }
}
