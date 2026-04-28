package com.kwai.network.framework.adRequest.info;

import androidx.annotation.Keep;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.u7;
import com.kwai.network.sdk.event.AllianceConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class Impression implements u7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f23994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f23995b = 0.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23996c = AllianceConstants.Currency.USD;

    @Keep
    public Impression() {
    }

    @Override // com.kwai.network.a.u7
    public final void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.u7
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C3139f.a(jSONObject, "tagid", this.f23994a);
        C3139f.a(jSONObject, "video", new JSONObject());
        C3139f.a(jSONObject, AllianceConstants.Request.BID_FLOOR_CURRENCY, this.f23996c);
        C3139f.a(jSONObject, AllianceConstants.Request.BID_FLOOR_PRICE, this.f23995b);
        if (jSONObject.length() == 0) {
            return null;
        }
        return jSONObject;
    }
}
