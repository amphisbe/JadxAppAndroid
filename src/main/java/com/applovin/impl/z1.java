package com.applovin.impl;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.TextureRenderKeys;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.Thread;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class z1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile ExecutorService f16413g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.applovin.impl.sdk.k f16415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.applovin.impl.sdk.o f16416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y1.b f16417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f16418d = Z1.a.s();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f16419e = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f16412f = (int) TimeUnit.SECONDS.toMillis(30);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f16414h = new Object();

    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: com.applovin.impl.z1$a$a, reason: collision with other inner class name */
        public class C0038a implements Thread.UncaughtExceptionHandler {
            public C0038a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                z1.this.f16415a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    z1.this.f16415a.O().a("HealthEventsReporter", "Caught unhandled exception", th);
                }
            }
        }

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppLovinSdk:health_events_reporter");
            thread.setDaemon(true);
            thread.setPriority(((Integer) z1.this.f16415a.a(l4.f14373Q)).intValue());
            thread.setUncaughtExceptionHandler(new C0038a());
            return thread;
        }
    }

    public z1(com.applovin.impl.sdk.k kVar, y1.b bVar) {
        this.f16415a = kVar;
        this.f16416b = kVar.O();
        this.f16417c = bVar;
        a();
    }

    private void c(y1 y1Var, List list) {
        HttpURLConnection httpURLConnection;
        Throwable th;
        if (y1Var.a() == y1.b.AD || y1Var.a() == y1.b.MEDIATED_AD || y1Var.a() == y1.b.USER_SESSION || !a7.a(((Integer) this.f16415a.a(l4.f14627z)).intValue())) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            try {
                httpURLConnection = (HttpURLConnection) a(y1Var, map).openConnection();
            } catch (Throwable th2) {
                httpURLConnection = null;
                th = th2;
            }
            try {
                int i7 = f16412f;
                httpURLConnection.setConnectTimeout(i7);
                httpURLConnection.setReadTimeout(i7);
                httpURLConnection.setDefaultUseCaches(false);
                httpURLConnection.setAllowUserInteraction(false);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setDoOutput(false);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("AppLovin-Event-Type", y1Var.b());
                int responseCode = httpURLConnection.getResponseCode();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16416b.a("HealthEventsReporter", y1Var.b() + " reported with code " + responseCode + " and extra parameters " + map);
                }
                this.f16418d.put(y1Var, Long.valueOf(System.currentTimeMillis()));
            } catch (Throwable th3) {
                th = th3;
                try {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f16416b.d("HealthEventsReporter", "Failed to report " + y1Var.b() + " with extra parameters " + map, th);
                    }
                    a7.a(httpURLConnection, this.f16415a);
                } finally {
                    a7.a(httpURLConnection, this.f16415a);
                }
            }
        }
    }

    public void d(y1 y1Var, Map map) {
        a(y1Var, map, 0L);
    }

    private void a() {
        if (f16413g != null) {
            return;
        }
        synchronized (f16414h) {
            try {
                if (f16413g != null) {
                    return;
                }
                f16413g = Executors.newFixedThreadPool(1, new a());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void d(y1 y1Var, List list) {
        String str = (String) this.f16415a.a(l4.f14261A);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        double dA = y1Var.a(this.f16415a);
        if (a7.a(dA)) {
            if (((Boolean) this.f16415a.a(l4.f14308G)).booleanValue()) {
                a(str, y1Var, a(y1Var, dA, list));
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                f16413g.execute(new S4.f(this, str, y1Var, a(y1Var, dA, Collections.singletonList((Map) it.next()))));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(String str, y1 y1Var, JSONObject jSONObject) {
        HttpURLConnection httpURLConnection = null;
        try {
            URL url = new URL(str);
            byte[] bytes = jSONObject.toString().getBytes("UTF-8");
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
            try {
                int i7 = f16412f;
                httpURLConnection2.setConnectTimeout(i7);
                httpURLConnection2.setReadTimeout(i7);
                httpURLConnection2.setRequestProperty(CommonGatewayClient.HEADER_CONTENT_TYPE, "application/json; charset=utf-8");
                httpURLConnection2.setDefaultUseCaches(false);
                httpURLConnection2.setAllowUserInteraction(false);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.setInstanceFollowRedirects(true);
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setFixedLengthStreamingMode(bytes.length);
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setRequestProperty("AppLovin-Event-Type", y1Var.b());
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                outputStream.write(bytes);
                outputStream.close();
                int responseCode = httpURLConnection2.getResponseCode();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16416b.a("HealthEventsReporter", y1Var.b() + " reported with code " + responseCode);
                }
                this.f16418d.put(y1Var, Long.valueOf(System.currentTimeMillis()));
                a7.a(httpURLConnection2, this.f16415a);
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                try {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f16416b.d("HealthEventsReporter", "Failed to report " + y1Var.b(), th);
                    }
                } finally {
                    a7.a(httpURLConnection, this.f16415a);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void a(y1 y1Var, String str) {
        a(y1Var, str, new HashMap());
    }

    public void a(y1 y1Var, String str, Map map) {
        map.put("source", str);
        d(y1Var, map);
    }

    public void a(y1 y1Var, String str, Map map, String str2) {
        if (!StringUtils.isValidString(str2) || this.f16419e.add(str2)) {
            map.put("source", str);
            a(y1Var, str, map);
        }
    }

    public void a(y1 y1Var, Map map, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        a(y1Var, arrayList, j);
    }

    public void a(y1 y1Var, List list, long j) {
        if (a(y1Var, j)) {
            return;
        }
        try {
            if (a7.h()) {
                f16413g.execute(new F0.F(24, this, y1Var, list));
            } else {
                b(y1Var, list);
            }
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16416b.d("HealthEventsReporter", "Failed to report " + y1Var.b() + " with extra parameters collection " + list, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(y1 y1Var, List list) {
        if (AppLovinSdkUtils.isEmulator()) {
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16416b.a("HealthEventsReporter", "Reporting " + y1Var.b() + " with extra parameters collection " + list);
        }
        if (this.f16417c != y1Var.a()) {
            g1.a("Health event " + y1Var.b() + " category: " + y1Var.a() + " does not match the reporter category: " + this.f16417c, new Object[0]);
        }
        c(y1Var, list);
        d(y1Var, list);
    }

    private Map c(y1 y1Var, Map map) {
        HashMap map2 = new HashMap(map);
        if (y1Var == y1.f16353u0) {
            map2.remove("details");
        }
        return map2;
    }

    private Map b(y1 y1Var, Map map) {
        HashMap map2 = new HashMap();
        map2.put("type", y1Var.b());
        if (y1Var == y1.f16345q0 || y1Var == y1.f16297F0 || y1Var == y1.f16293D0) {
            if (((Boolean) this.f16415a.a(l4.f14465d4)).booleanValue()) {
                CollectionUtils.putStringIfValid("wvvc", String.valueOf(a8.d()), map2);
                CollectionUtils.putStringIfValid("wvv", a8.c(), map2);
                CollectionUtils.putStringIfValid("wvpn", a8.b(), map2);
            }
            CollectionUtils.putStringIfValid("oglv", this.f16415a.B().I(), map2);
        }
        Map mapL = this.f16415a.B().L();
        map2.put("platform", String.valueOf(mapL.get("platform")));
        map2.put("country_code", String.valueOf(mapL.get("country_code")));
        map2.put("cc", this.f16415a.w().getCountryCode());
        map2.put("applovin_random_token", this.f16415a.h0());
        map2.put("compass_random_token", this.f16415a.v());
        map2.put("model", Build.MODEL);
        map2.put("brand", Build.MANUFACTURER);
        map2.put("brand_name", Build.BRAND);
        map2.put("hardware", Build.HARDWARE);
        map2.put("revision", Build.DEVICE);
        map2.put("os", Build.VERSION.RELEASE);
        map2.put("api_level", String.valueOf(Build.VERSION.SDK_INT));
        map2.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, String.valueOf(AppLovinSdk.VERSION));
        CollectionUtils.putStringIfValid("ad_review_sdk_version", C1099i.b(), map2);
        map2.put("md", (String) this.f16415a.a(l4.f14580t));
        b(map2);
        a(map2);
        if (map != null) {
            map2.putAll(c(y1Var, map));
        }
        return map2;
    }

    private URL a(y1 y1Var, Map map) throws UnsupportedEncodingException {
        StringBuilder sb2 = new StringBuilder("https://ms.applovin.com/1.0/sdk/error?");
        Iterator it = b(y1Var, map).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String strEncode = URLEncoder.encode((String) entry.getKey(), "UTF-8");
            String strEncode2 = URLEncoder.encode((String) entry.getValue(), "UTF-8");
            sb2.append(strEncode);
            sb2.append("=");
            sb2.append(strEncode2);
            if (it.hasNext()) {
                sb2.append("&");
            }
        }
        return new URL(sb2.toString());
    }

    private JSONObject a(y1 y1Var, double d9, List list) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putLong(jSONObject, "ts_ms", System.currentTimeMillis());
        if (y1Var == y1.f16345q0 || y1Var == y1.f16297F0 || y1Var == y1.f16293D0) {
            if (((Boolean) this.f16415a.a(l4.f14465d4)).booleanValue()) {
                JsonUtils.putStringIfValid(jSONObject, "wvvc", String.valueOf(a8.d()));
                JsonUtils.putStringIfValid(jSONObject, "wvv", a8.c());
                JsonUtils.putStringIfValid(jSONObject, "wvpn", a8.b());
            }
            JsonUtils.putStringIfValid(jSONObject, "oglv", this.f16415a.B().I());
        }
        JSONObject jSONObject2 = new JSONObject();
        Map mapL = this.f16415a.B().L();
        JsonUtils.putObject(jSONObject2, "platform", mapL.get("platform"));
        JsonUtils.putObject(jSONObject2, "os", mapL.get("os"));
        JsonUtils.putObject(jSONObject2, "brand", mapL.get("brand"));
        JsonUtils.putObject(jSONObject2, "model", mapL.get("model"));
        JsonUtils.putObject(jSONObject2, "revision", mapL.get("revision"));
        JsonUtils.putObject(jSONObject2, "country_code", mapL.get("country_code"));
        JsonUtils.putObject(jSONObject2, "cc", this.f16415a.w().getCountryCode());
        JsonUtils.putObject(jSONObject2, "applovin_random_token", this.f16415a.h0());
        JsonUtils.putObject(jSONObject2, "ad_review_sdk_version", StringUtils.emptyIfNull(C1099i.b()));
        Map mapD = this.f16415a.B().D();
        JsonUtils.putObject(jSONObject2, TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, mapD.get(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION));
        JsonUtils.putObject(jSONObject2, "plugin_version", this.f16415a.a(l4.f14272B3));
        JsonUtils.putObject(jSONObject2, "app_version", mapD.get("app_version"));
        JsonUtils.putObject(jSONObject2, CampaignEx.JSON_KEY_PACKAGE_NAME, mapD.get(CampaignEx.JSON_KEY_PACKAGE_NAME));
        JsonUtils.putObject(jSONObject2, "first_install", Boolean.toString(Boolean.TRUE.equals((Boolean) mapD.get("first_install_v2"))));
        JsonUtils.putObject(jSONObject2, "md", this.f16415a.a(l4.f14580t));
        JsonUtils.putObject(jSONObject2, "mediation_provider", this.f16415a.V());
        SessionTracker sessionTrackerM0 = this.f16415a.m0();
        JsonUtils.putObject(jSONObject2, "app_state", sessionTrackerM0.getCurrentApplicationState().b());
        JsonUtils.putObject(jSONObject2, "app_state_duration_ms", Long.valueOf(sessionTrackerM0.getCurrentApplicationStateDurationMillis()));
        JsonUtils.putObject(jSONObject2, "session_id", sessionTrackerM0.getSessionId());
        JsonUtils.putObject(jSONObject2, "session_duration_ms", Long.valueOf(System.currentTimeMillis() - com.applovin.impl.sdk.k.n()));
        JsonUtils.putObject(jSONObject, "shared_fields", jSONObject2);
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            JSONObject jSONObject3 = new JSONObject();
            JsonUtils.putDouble(jSONObject3, "ts_ms", System.currentTimeMillis());
            JsonUtils.putString(jSONObject3, "type", y1Var.b());
            JsonUtils.putDouble(jSONObject3, "weight", d9);
            JsonUtils.putString(jSONObject3, AppLovinEventTypes.USER_COMPLETED_LEVEL, "DEBUG");
            a(map);
            JsonUtils.putAll(jSONObject3, (Map<String, ?>) map);
            jSONArray.put(jSONObject3);
        }
        JsonUtils.putObject(jSONObject, "events", jSONArray);
        return jSONObject;
    }

    private void b(Map map) {
        String packageName;
        PackageInfo packageInfo;
        String str = "";
        try {
            PackageManager packageManager = com.applovin.impl.sdk.k.o().getPackageManager();
            packageName = com.applovin.impl.sdk.k.o().getPackageName();
            try {
                packageInfo = packageManager.getPackageInfo(packageName, 0);
            } catch (Throwable unused) {
                packageInfo = null;
            }
        } catch (Throwable unused2) {
            packageName = "";
        }
        map.put(CampaignEx.JSON_KEY_PACKAGE_NAME, packageName);
        if (packageInfo != null) {
            str = packageInfo.versionName;
        }
        map.put("app_version", str);
        map.put("app_version_code", String.valueOf(packageInfo != null ? packageInfo.versionCode : 0));
    }

    private void a(Map map) {
        if (map == null) {
            return;
        }
        Object objA = this.f16415a.I().a();
        if (objA instanceof com.applovin.impl.sdk.ad.b) {
            map.put("fs_ad_network", "AppLovin");
            map.put("fs_ad_creative_id", Long.toString(((com.applovin.impl.sdk.ad.b) objA).getAdIdNumber()));
        } else if (objA instanceof q2) {
            q2 q2Var = (q2) objA;
            map.put("fs_ad_network", q2Var.getNetworkName());
            map.put("fs_ad_creative_id", q2Var.getCreativeId());
        } else {
            map.put("fs_ad_network", "None");
            map.put("fs_ad_creative_id", "None");
        }
    }

    private boolean a(y1 y1Var, long j) {
        Long l9 = (Long) this.f16418d.get(y1Var);
        return System.currentTimeMillis() - (l9 != null ? l9.longValue() : -1L) < j;
    }
}
