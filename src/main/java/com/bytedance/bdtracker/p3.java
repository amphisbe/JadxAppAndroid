package com.bytedance.bdtracker;

import android.text.TextUtils;
import com.bytedance.applog.log.EventBus;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class p3 implements EventBus.DataFetcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HttpURLConnection f17867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f17869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f17870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte f17871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f17872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o3 f17873g;

    public p3(o3 o3Var, HttpURLConnection httpURLConnection, String str, String str2, JSONObject jSONObject, byte b8, long j) {
        this.f17873g = o3Var;
        this.f17867a = httpURLConnection;
        this.f17868b = str;
        this.f17869c = str2;
        this.f17870d = jSONObject;
        this.f17871e = b8;
        this.f17872f = j;
    }

    @Override // com.bytedance.applog.log.EventBus.DataFetcher
    public Object fetch() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            Map<String, List<String>> requestProperties = this.f17867a.getRequestProperties();
            if (!requestProperties.isEmpty()) {
                for (Map.Entry<String, List<String>> entry : requestProperties.entrySet()) {
                    jSONObject2.put(entry.getKey(), TextUtils.join(",", entry.getValue()));
                }
            }
            jSONObject.put("appId", this.f17873g.f17848b.f17470m);
            jSONObject.put("nid", this.f17868b);
            jSONObject.put("url", this.f17869c);
            jSONObject.put("data", this.f17870d);
            jSONObject.put("header", jSONObject2);
            jSONObject.put("method", (int) this.f17871e);
            jSONObject.put("time", this.f17872f);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
