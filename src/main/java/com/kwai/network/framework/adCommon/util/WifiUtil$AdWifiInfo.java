package com.kwai.network.framework.adCommon.util;

import androidx.annotation.Keep;
import com.applovin.sdk.AppLovinEventTypes;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.u7;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class WifiUtil$AdWifiInfo implements u7 {
    @Keep
    public WifiUtil$AdWifiInfo() {
    }

    @Override // com.kwai.network.a.u7
    public final void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.u7
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C3139f.a(jSONObject, AppLovinEventTypes.USER_COMPLETED_LEVEL, 0);
        C3139f.a(jSONObject, "ssid", (String) null);
        C3139f.a(jSONObject, "bssid", (String) null);
        return jSONObject;
    }
}
