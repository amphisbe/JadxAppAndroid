package com.google.android.gms.internal.ads;

import com.ss.texturerender.TextureRenderKeys;
import java.util.Map;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzccz implements zzbkf {
    private final zzdma zza;

    public zzccz(zzdma zzdmaVar) {
        this.zza = zzdmaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbkf
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        String str = (String) map.get(TextureRenderKeys.KEY_IS_ACTION);
        if (str == null) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Action missing from video GMSG.");
        } else if (str.equals("src")) {
            String str2 = (String) map.get("src");
            if (str2 == null) {
                int i9 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("src missing from video GMSG.");
            } else {
                zzdma zzdmaVar = this.zza;
                zzdmaVar.zza.zzc(AbstractC3879d.h("mediaUrl", str2));
            }
        }
    }
}
