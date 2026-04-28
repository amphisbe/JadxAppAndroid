package com.kwai.network.framework.adRequest.info;

import androidx.annotation.Keep;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.u7;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class UserInfo implements u7 {
    @Keep
    public UserInfo() {
    }

    @Override // com.kwai.network.a.u7
    public final void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.u7
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        JSONObject json = GeoInfo.a().toJson();
        if (json != null) {
            C3139f.a(jSONObject, "geo", json);
        }
        C3139f.a(jSONObject, "id", (String) null);
        C3139f.a(jSONObject, "yob", 0);
        C3139f.a(jSONObject, "gender", (String) null);
        C3139f.a(jSONObject, "keywords", (String) null);
        if (jSONObject.length() == 0) {
            return null;
        }
        return jSONObject;
    }
}
