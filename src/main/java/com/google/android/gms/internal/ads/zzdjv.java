package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdjv {
    private final zzdsj zza;

    public zzdjv(zzdsj zzdsjVar) {
        this.zza = zzdsjVar;
    }

    public final void zza(@Nullable View view, zzfca zzfcaVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zznn)).booleanValue() || view == null) {
            return;
        }
        String str = true != com.google.android.gms.ads.internal.util.zzac.zza(view) ? "0" : "1";
        zzdsi zzdsiVarZza = this.zza.zza();
        zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, "hcp");
        zzdsiVarZza.zzb("hcp", str);
        zzdsiVarZza.zzc(zzfcaVar);
        zzdsiVarZza.zzj();
    }
}
