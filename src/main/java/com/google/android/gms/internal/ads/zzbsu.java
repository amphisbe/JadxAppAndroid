package com.google.android.gms.internal.ads;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaFormat;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class zzbsu {
    private final zzcfg zza;
    private final String zzb;

    public zzbsu(zzcfg zzcfgVar, String str) {
        this.zza = zzcfgVar;
        this.zzb = str;
    }

    public final void zzg(int i7, int i9, int i10, int i11) {
        try {
            this.zza.zze("onDefaultPositionReceived", new JSONObject().put(TextureRenderKeys.KEY_IS_X, i7).put(TextureRenderKeys.KEY_IS_Y, i9).put("width", i10).put("height", i11));
        } catch (JSONException e2) {
            int i12 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Error occurred while dispatching default position.", e2);
        }
    }

    public final void zzh(String str) {
        try {
            JSONObject jSONObjectPut = new JSONObject().put(PglCryptUtils.KEY_MESSAGE, str).put(TextureRenderKeys.KEY_IS_ACTION, this.zzb);
            zzcfg zzcfgVar = this.zza;
            if (zzcfgVar != null) {
                zzcfgVar.zze("onError", jSONObjectPut);
            }
        } catch (JSONException e2) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Error occurred while dispatching error event.", e2);
        }
    }

    public final void zzi(String str) {
        try {
            this.zza.zze("onReadyEventReceived", new JSONObject().put("js", str));
        } catch (JSONException e2) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Error occurred while dispatching ready Event.", e2);
        }
    }

    public final void zzj(int i7, int i9, int i10, int i11, float f5, int i12) {
        try {
            this.zza.zze("onScreenInfoChanged", new JSONObject().put("width", i7).put("height", i9).put("maxSizeWidth", i10).put("maxSizeHeight", i11).put("density", f5).put(MediaFormat.KEY_ROTATION, i12));
        } catch (JSONException e2) {
            int i13 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Error occurred while obtaining screen information.", e2);
        }
    }

    public final void zzk(int i7, int i9, int i10, int i11) {
        try {
            this.zza.zze("onSizeChanged", new JSONObject().put(TextureRenderKeys.KEY_IS_X, i7).put(TextureRenderKeys.KEY_IS_Y, i9).put("width", i10).put("height", i11));
        } catch (JSONException e2) {
            int i12 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Error occurred while dispatching size change.", e2);
        }
    }

    public final void zzl(String str) {
        try {
            this.zza.zze("onStateChanged", new JSONObject().put("state", str));
        } catch (JSONException e2) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Error occurred while dispatching state change.", e2);
        }
    }
}
