package com.kwai.network.a;

import com.kwai.network.library.crash.model.ExceptionRemoteConfig;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class iq implements v7<ExceptionRemoteConfig> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        ExceptionRemoteConfig exceptionRemoteConfig = (ExceptionRemoteConfig) u7Var;
        if (jSONObject == null) {
            return;
        }
        exceptionRemoteConfig.f24024a = jSONObject.optInt("funcSwitch");
        exceptionRemoteConfig.f24025b = jSONObject.optString("minSdkVersion");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(exceptionRemoteConfig.f24025b)) {
            exceptionRemoteConfig.f24025b = "";
        }
        exceptionRemoteConfig.f24026c = jSONObject.optInt("sdkType");
        exceptionRemoteConfig.f24027d = jSONObject.optString("md5V7");
        if (obj.toString().equals(exceptionRemoteConfig.f24027d)) {
            exceptionRemoteConfig.f24027d = "";
        }
        exceptionRemoteConfig.f24028e = jSONObject.optString("md5V8");
        if (obj.toString().equals(exceptionRemoteConfig.f24028e)) {
            exceptionRemoteConfig.f24028e = "";
        }
        exceptionRemoteConfig.f24029f = jSONObject.optString("version");
        if (obj.toString().equals(exceptionRemoteConfig.f24029f)) {
            exceptionRemoteConfig.f24029f = "";
        }
        exceptionRemoteConfig.f24030g = jSONObject.optString("v7Url");
        if (obj.toString().equals(exceptionRemoteConfig.f24030g)) {
            exceptionRemoteConfig.f24030g = "";
        }
        exceptionRemoteConfig.f24031h = jSONObject.optString("v8Url");
        if (obj.toString().equals(exceptionRemoteConfig.f24031h)) {
            exceptionRemoteConfig.f24031h = "";
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        ExceptionRemoteConfig exceptionRemoteConfig = (ExceptionRemoteConfig) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i7 = exceptionRemoteConfig.f24024a;
        if (i7 != 0) {
            C3139f.a(jSONObject, "funcSwitch", i7);
        }
        String str = exceptionRemoteConfig.f24025b;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "minSdkVersion", exceptionRemoteConfig.f24025b);
        }
        int i9 = exceptionRemoteConfig.f24026c;
        if (i9 != 0) {
            C3139f.a(jSONObject, "sdkType", i9);
        }
        String str2 = exceptionRemoteConfig.f24027d;
        if (str2 != null && !str2.equals("")) {
            C3139f.a(jSONObject, "md5V7", exceptionRemoteConfig.f24027d);
        }
        String str3 = exceptionRemoteConfig.f24028e;
        if (str3 != null && !str3.equals("")) {
            C3139f.a(jSONObject, "md5V8", exceptionRemoteConfig.f24028e);
        }
        String str4 = exceptionRemoteConfig.f24029f;
        if (str4 != null && !str4.equals("")) {
            C3139f.a(jSONObject, "version", exceptionRemoteConfig.f24029f);
        }
        String str5 = exceptionRemoteConfig.f24030g;
        if (str5 != null && !str5.equals("")) {
            C3139f.a(jSONObject, "v7Url", exceptionRemoteConfig.f24030g);
        }
        String str6 = exceptionRemoteConfig.f24031h;
        if (str6 != null && !str6.equals("")) {
            C3139f.a(jSONObject, "v8Url", exceptionRemoteConfig.f24031h);
        }
        return jSONObject;
    }
}
