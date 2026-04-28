package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zzbnb {
    public static void zza(zzbnc zzbncVar, String str, Map map) {
        try {
            zzbncVar.zze(str, com.google.android.gms.ads.internal.client.zzbb.zzb().zzo(map));
        } catch (JSONException unused) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Could not convert parameters to JSON.");
        }
    }

    public static void zzb(zzbnc zzbncVar, String str, JSONObject jSONObject) {
        StringBuilder sbQ = Z1.a.q("(window.AFMA_ReceiveMessage || function() {})('", str, "',", jSONObject.toString(), ");");
        String string = sbQ.toString();
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zze("Dispatching AFMA event: ".concat(string));
        zzbncVar.zza(sbQ.toString());
    }

    public static void zzc(zzbnc zzbncVar, String str, String str2) {
        zzbncVar.zza(str + "(" + str2 + ");");
    }

    public static void zzd(zzbnc zzbncVar, String str, JSONObject jSONObject) {
        zzbncVar.zzb(str, jSONObject.toString());
    }
}
