package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNPackInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class mq implements v7<KNPackInfo> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        KNPackInfo kNPackInfo = (KNPackInfo) u7Var;
        if (jSONObject == null) {
            return;
        }
        kNPackInfo.riaidBase64Str = jSONObject.optString("riaidBase64Str");
        if (JSONObject.NULL.toString().equals(kNPackInfo.riaidBase64Str)) {
            kNPackInfo.riaidBase64Str = "";
        }
        KNPackInfo.VideoInfo videoInfo = new KNPackInfo.VideoInfo();
        kNPackInfo.videoInfo = videoInfo;
        videoInfo.parseJson(jSONObject.optJSONObject("videoInfo"));
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        KNPackInfo kNPackInfo = (KNPackInfo) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = kNPackInfo.riaidBase64Str;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "riaidBase64Str", kNPackInfo.riaidBase64Str);
        }
        C3139f.a(jSONObject, "videoInfo", (u7) kNPackInfo.videoInfo);
        return jSONObject;
    }
}
