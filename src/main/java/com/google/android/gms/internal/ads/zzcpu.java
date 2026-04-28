package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcpu implements zzcws {

    @Nullable
    private final zzcfg zza;
    private final zzdsj zzb;
    private final zzfca zzc;

    public zzcpu(@Nullable zzcfg zzcfgVar, zzdsj zzdsjVar, zzfca zzfcaVar) {
        this.zza = zzcfgVar;
        this.zzb = zzdsjVar;
        this.zzc = zzfcaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcws
    public final void zzt() {
        zzcfg zzcfgVar;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zznn)).booleanValue() || (zzcfgVar = this.zza) == null) {
            return;
        }
        String str = true != com.google.android.gms.ads.internal.util.zzac.zza(zzcfgVar.zzF()) ? "0" : "1";
        zzdsi zzdsiVarZza = this.zzb.zza();
        zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, "hcp");
        zzdsiVarZza.zzb("hcp", str);
        zzdsiVarZza.zzc(this.zzc);
        zzdsiVarZza.zzj();
    }
}
