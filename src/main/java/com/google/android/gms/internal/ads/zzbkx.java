package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbkx implements zzbkf {
    private final zzbkw zza;

    public zzbkx(zzbkw zzbkwVar) {
        this.zza = zzbkwVar;
    }

    public static void zzb(zzcfg zzcfgVar, zzbkw zzbkwVar) {
        zzcfgVar.zzag("/reward", new zzbkx(zzbkwVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbkf
    public final void zza(Object obj, Map map) {
        String str = (String) map.get(TextureRenderKeys.KEY_IS_ACTION);
        if (!"grant".equals(str)) {
            if ("video_start".equals(str)) {
                this.zza.zzc();
                return;
            } else {
                if ("video_complete".equals(str)) {
                    this.zza.zzb();
                    return;
                }
                return;
            }
        }
        zzbwo zzbwoVar = null;
        try {
            int i7 = Integer.parseInt((String) map.get("amount"));
            String str2 = (String) map.get("type");
            if (!TextUtils.isEmpty(str2)) {
                zzbwoVar = new zzbwo(str2, i7);
            }
        } catch (NumberFormatException e2) {
            int i9 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Unable to parse reward amount.", e2);
        }
        this.zza.zza(zzbwoVar);
    }
}
