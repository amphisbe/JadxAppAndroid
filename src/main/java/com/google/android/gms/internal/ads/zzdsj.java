package com.google.android.gms.internal.ads;

import com.ss.texturerender.TextureRenderKeys;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdsj {
    private final zzdso zza;
    private final Executor zzb;
    private final Map zzc;

    public zzdsj(zzdso zzdsoVar, Executor executor) {
        this.zza = zzdsoVar;
        this.zzc = zzdsoVar.zza();
        this.zzb = executor;
    }

    public final zzdsi zza() {
        zzdsi zzdsiVar = new zzdsi(this);
        zzdsi.zza(zzdsiVar);
        return zzdsiVar;
    }

    public final void zze() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzma)).booleanValue()) {
            zzdsi zzdsiVarZza = zza();
            zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, "pecr");
            zzdsiVarZza.zzj();
        }
    }
}
