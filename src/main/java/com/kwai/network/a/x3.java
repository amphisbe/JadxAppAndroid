package com.kwai.network.a;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.adjust.sdk.Constants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import k8.InterfaceC3785a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class x3 implements dn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Context f23668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final InterfaceC3785a f23671d;

    public x3(@Nullable Context context, @Nullable String str, long j, @Nullable InterfaceC3785a interfaceC3785a) {
        this.f23668a = context;
        this.f23669b = j;
        this.f23670c = str;
        this.f23671d = interfaceC3785a;
    }

    @Override // com.kwai.network.a.dn
    public void a(@NonNull w0 w0Var) throws JSONException {
        gc.a("ConversionOrUrlEventConsume", "onConversionEvent ");
        InterfaceC3785a interfaceC3785a = this.f23671d;
        if (interfaceC3785a != null) {
            interfaceC3785a.onAdClick();
        }
        String strA = C3139f.a(this.f23668a, w0Var.f23542a, w0Var.f23543b);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        String str = this.f23670c;
        long j = this.f23669b;
        String str2 = w0Var.f23542a;
        String str3 = w0Var.f23543b;
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            jSONObject.put("track_id", str);
        }
        jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, j);
        if (strA != null) {
            jSONObject.put("msg", str);
        }
        if (str2 != null) {
            jSONObject.put("url", str2);
        }
        if (str3 != null) {
            jSONObject.put(Constants.DEEPLINK, str3);
        }
        ((d9) c9.f21863c).b("alliance_open_land_page_failed", jSONObject);
    }
}
