package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNPackInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cq implements v7<KNPackInfo.VideoInfo.CDN> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        KNPackInfo.VideoInfo.CDN cdn = (KNPackInfo.VideoInfo.CDN) u7Var;
        if (jSONObject == null) {
            return;
        }
        cdn.url = jSONObject.optString("url");
        if (JSONObject.NULL.toString().equals(cdn.url)) {
            cdn.url = "";
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        KNPackInfo.VideoInfo.CDN cdn = (KNPackInfo.VideoInfo.CDN) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = cdn.url;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "url", cdn.url);
        }
        return jSONObject;
    }
}
