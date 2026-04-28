package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
final class zzbjv implements zzbkf {
    @Override // com.google.android.gms.internal.ads.zzbkf
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfg zzcfgVar = (zzcfg) obj;
        try {
            JSONArray jSONArray = new JSONArray((String) map.get("args"));
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(zzcfgVar.getContext()).edit();
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                editorEdit.remove(jSONArray.getString(i7));
            }
            editorEdit.apply();
        } catch (JSONException e2) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e2, "GMSG clear local storage keys handler");
        }
    }
}
