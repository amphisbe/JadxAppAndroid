package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import org.json.JSONException;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
final class zzdtn {

    @Nullable
    private Long zza;
    private final String zzb;

    @Nullable
    private String zzc;

    @Nullable
    private Integer zzd;

    @Nullable
    private String zze;

    @Nullable
    private Integer zzf;

    public /* synthetic */ zzdtn(String str, zzdto zzdtoVar) {
        this.zzb = str;
    }

    public static /* bridge */ /* synthetic */ String zza(zzdtn zzdtnVar) {
        String str = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzku);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("objectId", zzdtnVar.zza);
            jSONObject.put("eventCategory", zzdtnVar.zzb);
            jSONObject.putOpt(NotificationCompat.CATEGORY_EVENT, zzdtnVar.zzc);
            jSONObject.putOpt("errorCode", zzdtnVar.zzd);
            jSONObject.putOpt("rewardType", zzdtnVar.zze);
            jSONObject.putOpt("rewardAmount", zzdtnVar.zzf);
        } catch (JSONException unused) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Could not convert parameters to JSON.");
        }
        return AbstractC4549a.s(str, "(\"h5adsEvent\",", jSONObject.toString(), ");");
    }
}
