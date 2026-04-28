package com.kwai.network.framework.adRequest.info;

import androidx.annotation.Keep;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.u7;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class AppInfo implements u7 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static JSONObject f23950g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f23951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f23952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f23954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f23955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f23956f;

    @Keep
    public AppInfo() {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject a() {
        /*
            org.json.JSONObject r0 = com.kwai.network.framework.adRequest.info.AppInfo.f23950g
            if (r0 != 0) goto L5
            goto L33
        L5:
            java.lang.String r1 = "id"
            java.lang.String r1 = r0.optString(r1)
            java.lang.String r2 = "name"
            java.lang.String r0 = r0.optString(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L33
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L1e
            goto L33
        L1e:
            com.kwai.network.sdk.api.SdkConfig r2 = com.kwai.network.a.C3139f.f22037b
            java.lang.String r2 = r2.appId
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L33
            com.kwai.network.sdk.api.SdkConfig r1 = com.kwai.network.a.C3139f.f22037b
            java.lang.String r1 = r1.appName
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L33
            goto L70
        L33:
            com.kwai.network.framework.adRequest.info.AppInfo r0 = new com.kwai.network.framework.adRequest.info.AppInfo
            r0.<init>()
            com.kwai.network.sdk.api.SdkConfig r1 = com.kwai.network.a.C3139f.f22037b
            java.lang.String r2 = r1.appId
            r0.f23951a = r2
            java.lang.String r1 = r1.appName
            r0.f23952b = r1
            android.content.Context r1 = com.kuaishou.commercial.utility.ioc.ServiceManager.getContext()
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r1 = r1.getPackageName()
            r0.f23953c = r1
            com.kwai.network.sdk.api.SdkConfig r1 = com.kwai.network.a.C3139f.f22037b
            if (r1 == 0) goto L5c
            java.lang.String r2 = r1.appDomain
            r0.f23955e = r2
            java.lang.String r1 = r1.appStoreUrl
            r0.f23956f = r1
        L5c:
            android.content.Context r1 = com.kuaishou.commercial.utility.ioc.ServiceManager.getContext()
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r1 = com.kwai.network.a.C3139f.a(r1)
            r0.f23954d = r1
            org.json.JSONObject r0 = r0.toJson()
            com.kwai.network.framework.adRequest.info.AppInfo.f23950g = r0
        L70:
            org.json.JSONObject r0 = com.kwai.network.framework.adRequest.info.AppInfo.f23950g
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.framework.adRequest.info.AppInfo.a():org.json.JSONObject");
    }

    @Override // com.kwai.network.a.u7
    public final void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.u7
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C3139f.a(jSONObject, "id", this.f23951a);
        C3139f.a(jSONObject, "name", this.f23952b);
        C3139f.a(jSONObject, "bundle", this.f23953c);
        C3139f.a(jSONObject, "domain", this.f23955e);
        C3139f.a(jSONObject, "storeurl", this.f23956f);
        C3139f.a(jSONObject, "ver", this.f23954d);
        return jSONObject;
    }
}
