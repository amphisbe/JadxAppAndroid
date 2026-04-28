package com.kwai.network.framework.adRequest.info;

import androidx.annotation.Keep;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.u7;
import com.kwai.network.sdk.api.SdkConfig;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class GeoInfo implements u7 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static GeoInfo f23990d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f23991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f23992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23993c;

    @Keep
    public GeoInfo() {
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x015c A[Catch: Exception -> 0x014e, TRY_LEAVE, TryCatch #3 {Exception -> 0x014e, blocks: (B:106:0x011d, B:108:0x0123, B:123:0x0156, B:125:0x015c, B:118:0x0148, B:121:0x0150, B:111:0x012a, B:113:0x012e, B:116:0x0141), top: B:165:0x011d, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.kwai.network.framework.adRequest.info.GeoInfo a() {
        /*
            Method dump skipped, instruction units count: 497
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.framework.adRequest.info.GeoInfo.a():com.kwai.network.framework.adRequest.info.GeoInfo");
    }

    @Override // com.kwai.network.a.u7
    public final void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.u7
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C3139f.a(jSONObject, "lat", this.f23991a);
        C3139f.a(jSONObject, "lon", this.f23992b);
        try {
            SdkConfig sdkConfig = C3139f.f22037b;
            C3139f.a(jSONObject, "country", "500000".equals(sdkConfig == null ? "" : sdkConfig.appId) ? "BR" : this.f23993c);
        } catch (Exception unused) {
            C3139f.a(jSONObject, "country", this.f23993c);
        }
        if (jSONObject.length() == 0) {
            return null;
        }
        return jSONObject;
    }
}
