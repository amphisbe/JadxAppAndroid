package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzfpt implements zzfol {
    private final Object zza;
    private final zzfpu zzb;
    private final zzfqf zzc;
    private final zzfoi zzd;

    public zzfpt(@NonNull Object obj, @NonNull zzfpu zzfpuVar, @NonNull zzfqf zzfqfVar, @NonNull zzfoi zzfoiVar, boolean z3) {
        this.zza = obj;
        this.zzb = zzfpuVar;
        this.zzc = zzfqfVar;
        this.zzd = zzfoiVar;
    }

    @Nullable
    private static String zzi(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        zzaug zzaugVarZza = zzauh.zza();
        zzaugVarZza.zzc(5);
        zzaugVarZza.zza(zzgxz.zzv(bArr, 0, bArr.length));
        return Base64.encodeToString(((zzauh) zzaugVarZza.zzbr()).zzaV(), 11);
    }

    @Nullable
    private final synchronized byte[] zzj(Map map, Map map2) {
        Object obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            obj = this.zza;
        } catch (Exception e2) {
            this.zzd.zzc(2007, System.currentTimeMillis() - jCurrentTimeMillis, e2);
            return null;
        }
        return (byte[]) obj.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(obj, null, map2);
    }

    @Override // com.google.android.gms.internal.ads.zzfol
    @Nullable
    public final synchronized String zza(Context context, String str, String str2, View view, Activity activity) {
        Map mapZza;
        mapZza = this.zzc.zza();
        mapZza.put("f", t.j);
        mapZza.put("ctx", context);
        mapZza.put(SRStrategy.MEDIAINFO_KEY_CACHE_SIZE, str2);
        mapZza.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, null);
        mapZza.put(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, view);
        mapZza.put("act", activity);
        return zzi(zzj(null, mapZza));
    }

    @Override // com.google.android.gms.internal.ads.zzfol
    @Nullable
    public final synchronized String zzb(Context context, String str, View view, Activity activity) {
        Map mapZzc;
        mapZzc = this.zzc.zzc();
        mapZzc.put("f", t.f21486c);
        mapZzc.put("ctx", context);
        mapZzc.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, null);
        mapZzc.put(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, view);
        mapZzc.put("act", activity);
        return zzi(zzj(null, mapZzc));
    }

    @Override // com.google.android.gms.internal.ads.zzfol
    @Nullable
    public final synchronized String zzc(Context context, String str) {
        Map mapZzb;
        mapZzb = this.zzc.zzb();
        mapZzb.put("f", CampaignEx.JSON_KEY_AD_Q);
        mapZzb.put("ctx", context);
        mapZzb.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, null);
        return zzi(zzj(null, mapZzb));
    }

    @Override // com.google.android.gms.internal.ads.zzfol
    public final synchronized void zzd(String str, MotionEvent motionEvent) throws zzfqd {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = new HashMap();
            map.put(IVideoEventLogger.LOG_CALLBACK_TIME, new Throwable());
            map.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, null);
            map.put("evt", motionEvent);
            Object obj = this.zza;
            obj.getClass().getDeclaredMethod("he", Map.class).invoke(obj, map);
            this.zzd.zzd(AuthApiStatusCodes.AUTH_API_SERVER_ERROR, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e2) {
            throw new zzfqd(2005, e2);
        }
    }

    public final synchronized int zze() throws zzfqd {
        Object obj;
        try {
            obj = this.zza;
        } catch (Exception e2) {
            throw new zzfqd(2006, e2);
        }
        return ((Integer) obj.getClass().getDeclaredMethod(CampaignEx.KEY_LOCAL_CHECK_STATE, null).invoke(obj, null)).intValue();
    }

    public final zzfpu zzf() {
        return this.zzb;
    }

    public final synchronized void zzg() throws zzfqd {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object obj = this.zza;
            obj.getClass().getDeclaredMethod("close", null).invoke(obj, null);
            this.zzd.zzd(3001, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e2) {
            throw new zzfqd(2003, e2);
        }
    }

    public final synchronized boolean zzh() throws zzfqd {
        Object obj;
        try {
            obj = this.zza;
        } catch (Exception e2) {
            throw new zzfqd(2001, e2);
        }
        return ((Boolean) obj.getClass().getDeclaredMethod("init", null).invoke(obj, null)).booleanValue();
    }
}
