package com.kwai.network.a;

import com.kwai.network.library.crash.config.FeatureConfig;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class jq implements v7<FeatureConfig> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        FeatureConfig featureConfig = (FeatureConfig) u7Var;
        if (jSONObject == null) {
            return;
        }
        featureConfig.f24012a = jSONObject.optString("appId");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(featureConfig.f24012a)) {
            featureConfig.f24012a = "";
        }
        featureConfig.f24013b = jSONObject.optString("pluginListenerName");
        if (obj.toString().equals(featureConfig.f24013b)) {
            featureConfig.f24013b = "";
        }
        featureConfig.f24014c = jSONObject.optString("reportMethodName");
        if (obj.toString().equals(featureConfig.f24014c)) {
            featureConfig.f24014c = "";
        }
        featureConfig.f24015d = jSONObject.optString("otherProxyClassName");
        if (obj.toString().equals(featureConfig.f24015d)) {
            featureConfig.f24015d = "";
        }
        featureConfig.f24016e = jSONObject.optString("otherFieldName");
        if (obj.toString().equals(featureConfig.f24016e)) {
            featureConfig.f24016e = "";
        }
        featureConfig.f24017f = jSONObject.optString("otherLevelFieldName");
        if (obj.toString().equals(featureConfig.f24017f)) {
            featureConfig.f24017f = "";
        }
        featureConfig.f24018g = jSONObject.optString("blockTag");
        if (obj.toString().equals(featureConfig.f24018g)) {
            featureConfig.f24018g = "";
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        FeatureConfig featureConfig = (FeatureConfig) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = featureConfig.f24012a;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "appId", featureConfig.f24012a);
        }
        String str2 = featureConfig.f24013b;
        if (str2 != null && !str2.equals("")) {
            C3139f.a(jSONObject, "pluginListenerName", featureConfig.f24013b);
        }
        String str3 = featureConfig.f24014c;
        if (str3 != null && !str3.equals("")) {
            C3139f.a(jSONObject, "reportMethodName", featureConfig.f24014c);
        }
        String str4 = featureConfig.f24015d;
        if (str4 != null && !str4.equals("")) {
            C3139f.a(jSONObject, "otherProxyClassName", featureConfig.f24015d);
        }
        String str5 = featureConfig.f24016e;
        if (str5 != null && !str5.equals("")) {
            C3139f.a(jSONObject, "otherFieldName", featureConfig.f24016e);
        }
        String str6 = featureConfig.f24017f;
        if (str6 != null && !str6.equals("")) {
            C3139f.a(jSONObject, "otherLevelFieldName", featureConfig.f24017f);
        }
        String str7 = featureConfig.f24018g;
        if (str7 != null && !str7.equals("")) {
            C3139f.a(jSONObject, "blockTag", featureConfig.f24018g);
        }
        return jSONObject;
    }
}
