package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbkv implements zzbkf {
    private final Object zza = new Object();
    private final Map zzb = new HashMap();

    @Override // com.google.android.gms.internal.ads.zzbkf
    public final void zza(Object obj, Map map) {
        String str = (String) map.get("id");
        String str2 = (String) map.get("fail");
        String str3 = (String) map.get("fail_reason");
        String str4 = (String) map.get("fail_stack");
        String str5 = (String) map.get("result");
        if (true == TextUtils.isEmpty(str4)) {
            str3 = "Unknown Fail Reason.";
        }
        String strConcat = TextUtils.isEmpty(str4) ? "" : "\n".concat(String.valueOf(str4));
        synchronized (this.zza) {
            try {
                zzbku zzbkuVar = (zzbku) this.zzb.remove(str);
                if (zzbkuVar == null) {
                    int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Received result for unexpected method invocation: " + str);
                    return;
                }
                if (!TextUtils.isEmpty(str2)) {
                    zzbkuVar.zza(str3 + strConcat);
                    return;
                }
                if (str5 == null) {
                    zzbkuVar.zzb(null);
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str5);
                    if (com.google.android.gms.ads.internal.util.zze.zzc()) {
                        com.google.android.gms.ads.internal.util.zze.zza("Result GMSG: " + jSONObject.toString(2));
                    }
                    zzbkuVar.zzb(jSONObject);
                } catch (JSONException e2) {
                    zzbkuVar.zza(e2.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final j6.c zzb(zzbnm zzbnmVar, String str, JSONObject jSONObject) {
        zzcak zzcakVar = new zzcak();
        com.google.android.gms.ads.internal.zzv.zzr();
        String string = UUID.randomUUID().toString();
        zzc(string, new zzbkt(this, zzcakVar));
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", string);
            jSONObject2.put("args", jSONObject);
            zzbnmVar.zzp(str, jSONObject2);
        } catch (Exception e2) {
            zzcakVar.zzd(e2);
        }
        return zzcakVar;
    }

    public final void zzc(String str, zzbku zzbkuVar) {
        synchronized (this.zza) {
            this.zzb.put(str, zzbkuVar);
        }
    }
}
