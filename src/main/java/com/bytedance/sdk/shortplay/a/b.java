package com.bytedance.sdk.shortplay.a;

import android.os.Build;
import com.apm.insight.MonitorCrash;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f18738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static InterfaceC0155b f18739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static a f18740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static MonitorCrash f18741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static boolean f18742e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f18744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f18745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Throwable f18746c;

        public a(String str, String str2, Throwable th) {
            this.f18744a = str;
            this.f18745b = str2;
            this.f18746c = th;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.b$b, reason: collision with other inner class name */
    public interface InterfaceC0155b {
        void a(String str, String str2, Throwable th);
    }

    public static void a(String str) {
        f18742e = true;
        f.a(b(str), "https://pangolin16.sgsnssdk.com/monitor/collect/c/session?version_code=1.6.0.0&device_platform=android&aid=10000003");
    }

    private static JSONObject b(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, "1.6.0.0");
            jSONObject3.put("host_app_id", f18738a);
            jSONObject2.putOpt("custom", jSONObject3);
            jSONObject2.put("os", "Android");
            jSONObject2.put(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, Build.VERSION.RELEASE);
            jSONObject2.put("device_model", Build.MODEL);
            jSONObject2.put("device_brand", Build.BRAND);
            jSONObject2.put("sdk_version_name", "0.0.5");
            jSONObject2.put("channel", "release");
            jSONObject2.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, "10000003");
            jSONObject2.put(TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE, 1600);
            jSONObject2.put("bd_did", str);
            jSONObject.putOpt("header", jSONObject2);
            jSONObject.putOpt("local_time", Long.valueOf(System.currentTimeMillis()));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(new JSONObject().put("local_time_ms", System.currentTimeMillis()));
            jSONObject.putOpt("launch", jSONArray);
        } catch (JSONException e2) {
            e.a("apm body build exception", e2);
        }
        return jSONObject;
    }
}
