package com.kwai.network.a;

import android.content.Context;
import com.adjust.sdk.Constants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.jvm.internal.Intrinsics;
import m8.InterfaceC3925a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class r4 implements dn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f23169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC3925a f23170d;

    public r4(Context context, String str, Long l9, InterfaceC3925a interfaceC3925a) {
        this.f23167a = context;
        this.f23168b = str;
        this.f23169c = l9;
        this.f23170d = interfaceC3925a;
    }

    @Override // com.kwai.network.a.dn
    public void a(w0 action) throws JSONException {
        Intrinsics.checkNotNullParameter(action, "action");
        a5.f21715a.b(this.f23168b, "onConversionEvent " + action.f23542a + ' ' + action.f23543b);
        InterfaceC3925a interfaceC3925a = this.f23170d;
        if (interfaceC3925a != null) {
            interfaceC3925a.onAdClick();
        }
        if (C3139f.a(this.f23167a, action.f23542a, action.f23543b) != null) {
            String str = this.f23168b;
            Long l9 = this.f23169c;
            String str2 = action.f23542a;
            String str3 = action.f23543b;
            JSONObject jSONObject = new JSONObject();
            if (str != null) {
                jSONObject.put("track_id", str);
            }
            if (l9 != null) {
                jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, l9.longValue());
            }
            jSONObject.put("msg", str);
            if (str2 != null) {
                jSONObject.put("url", str2);
            }
            if (str3 != null) {
                jSONObject.put(Constants.DEEPLINK, str3);
            }
            ((d9) c9.f21862b).b("alliance_open_land_page_failed", jSONObject);
        }
    }
}
