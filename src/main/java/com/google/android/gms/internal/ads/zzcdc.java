package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcdc implements zzbkf {
    @Override // com.google.android.gms.internal.ads.zzbkf
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzccb zzccbVar = (zzccb) obj;
        zzcgi zzcgiVarZzq = zzccbVar.zzq();
        if (zzcgiVarZzq == null) {
            try {
                zzcgi zzcgiVar = new zzcgi(zzccbVar, Float.parseFloat((String) map.get("duration")), "1".equals(map.get("customControlsAllowed")), "1".equals(map.get("clickToExpandAllowed")));
                zzccbVar.zzC(zzcgiVar);
                zzcgiVarZzq = zzcgiVar;
            } catch (NullPointerException e2) {
                e = e2;
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("Unable to parse videoMeta message.", e);
                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "VideoMetaGmsgHandler.onGmsg");
                return;
            } catch (NumberFormatException e10) {
                e = e10;
                int i72 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("Unable to parse videoMeta message.", e);
                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "VideoMetaGmsgHandler.onGmsg");
                return;
            }
        }
        float f5 = Float.parseFloat((String) map.get("duration"));
        boolean zEquals = "1".equals(map.get("muted"));
        float f10 = Float.parseFloat((String) map.get("currentTime"));
        int i9 = Integer.parseInt((String) map.get("playbackState"));
        if (i9 < 0 || i9 > 3) {
            i9 = 0;
        }
        String str = (String) map.get("aspectRatio");
        float f11 = TextUtils.isEmpty(str) ? 0.0f : Float.parseFloat(str);
        if (com.google.android.gms.ads.internal.util.client.zzo.zzm(3)) {
            com.google.android.gms.ads.internal.util.client.zzo.zze("Video Meta GMSG: currentTime : " + f10 + " , duration : " + f5 + " , isMuted : " + zEquals + " , playbackState : " + i9 + " , aspectRatio : " + str);
        }
        zzcgiVarZzq.zzr(f10, f5, i9, zEquals, f11);
    }
}
