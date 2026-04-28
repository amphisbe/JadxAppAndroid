package com.google.android.gms.internal.ads;

import Q1.h;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzflv implements h {
    final /* synthetic */ zzflw zza;

    public zzflv(zzflw zzflwVar) {
        Objects.requireNonNull(zzflwVar);
        this.zza = zzflwVar;
    }

    @Override // Q1.h
    public final void onPostMessage(WebView webView, Q1.d dVar, Uri uri, boolean z3, Q1.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject(dVar.a());
            String string = jSONObject.getString("method");
            String string2 = jSONObject.getJSONObject("data").getString("adSessionId");
            if (string.equals("startSession")) {
                zzflw.zze(this.zza, string2);
            } else if (string.equals("finishSession")) {
                zzflw.zzc(this.zza, string2);
            } else {
                zzfli.zza.getClass();
            }
        } catch (JSONException e2) {
            zzfnf.zza("Error parsing JS message in JavaScriptSessionService.", e2);
        }
    }
}
