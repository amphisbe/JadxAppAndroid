package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNPackInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ar implements v7<KNPackInfo.VideoInfo> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        KNPackInfo.VideoInfo videoInfo = (KNPackInfo.VideoInfo) u7Var;
        if (jSONObject == null) {
            return;
        }
        videoInfo.width = jSONObject.optInt("width");
        videoInfo.height = jSONObject.optInt("height");
        KNPackInfo.VideoInfo.CDN cdn = new KNPackInfo.VideoInfo.CDN();
        videoInfo.cdn = cdn;
        cdn.parseJson(jSONObject.optJSONObject("cdn"));
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        KNPackInfo.VideoInfo videoInfo = (KNPackInfo.VideoInfo) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i7 = videoInfo.width;
        if (i7 != 0) {
            C3139f.a(jSONObject, "width", i7);
        }
        int i9 = videoInfo.height;
        if (i9 != 0) {
            C3139f.a(jSONObject, "height", i9);
        }
        C3139f.a(jSONObject, "cdn", (u7) videoInfo.cdn);
        return jSONObject;
    }
}
