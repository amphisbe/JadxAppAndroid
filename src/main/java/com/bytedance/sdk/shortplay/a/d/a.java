package com.bytedance.sdk.shortplay.a.d;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.a.a.b;
import com.bytedance.sdk.a.a.c;
import com.bytedance.sdk.a.a.d;
import com.bytedance.sdk.shortplay.a.e;
import com.bytedance.sdk.shortplay.a.g;
import com.bytedance.sdk.shortplay.a.h;
import com.bytedance.sdk.shortplay.a.k;
import com.bytedance.sdk.shortplay.a.l;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.a.o;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Random f18797a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile c f18798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f18799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static JSONObject f18800d;

    public static int a(String str, int i7) {
        b bVar = a(l.a()).f18099a;
        return bVar == null ? i7 : bVar.a(str, i7);
    }

    public static c a(final Context context) {
        if (f18798b == null) {
            synchronized (a.class) {
                try {
                    if (f18798b == null) {
                        c cVar = new c(new d() { // from class: com.bytedance.sdk.shortplay.a.d.a.1

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            private final HashMap<String, String> f18802b = new HashMap<>();

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            private JSONObject f18803c;

                            /* JADX INFO: renamed from: d, reason: collision with root package name */
                            private long f18804d;

                            @Override // com.bytedance.sdk.a.a.d
                            public final ExecutorService a() {
                                return n.b();
                            }

                            @Override // com.bytedance.sdk.a.a.d
                            public final Context b() {
                                Context context2 = context;
                                return context2 != null ? context2 : l.a();
                            }

                            @Override // com.bytedance.sdk.a.a.d
                            public final String c() {
                                return "pssdk_strategy_center";
                            }

                            @Override // com.bytedance.sdk.a.a.d
                            public final Handler d() {
                                return new Handler(Looper.getMainLooper());
                            }

                            @Override // com.bytedance.sdk.a.a.d
                            public final String e() {
                                if (!TextUtils.isEmpty(a.f18799c)) {
                                    return a.f18799c;
                                }
                                String str = l.b().appId;
                                k.a();
                                String unused = a.f18799c = Uri.parse(k.a("/ps/shortplay/config")).buildUpon().appendQueryParameter(MBridgeConstans.APP_ID, str).build().toString();
                                return a.f18799c;
                            }

                            @Override // com.bytedance.sdk.a.a.d
                            public final JSONObject f() {
                                return this.f18803c;
                            }

                            @Override // com.bytedance.sdk.a.a.d
                            public final Map<String, String> g() {
                                if (this.f18804d == 0 || SystemClock.elapsedRealtime() - this.f18804d >= 60000) {
                                    this.f18802b.clear();
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("aos_api_level", Build.VERSION.SDK_INT);
                                        jSONObject.put(MBridgeConstans.APP_ID, l.b().appId);
                                        jSONObject.put("app_version", g.g());
                                        jSONObject.put("conn_type", com.bytedance.sdk.shortplay.a.e.a.b());
                                        jSONObject.put("device_city", g.h());
                                        jSONObject.put("gaid", g.c());
                                        jSONObject.put(MediaFormat.KEY_LANGUAGE, g.b());
                                        jSONObject.put("locale_language", g.i());
                                        jSONObject.put("model", Build.MODEL);
                                        jSONObject.put("os", 1);
                                        jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, Build.VERSION.RELEASE);
                                        jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, l.a().getPackageName());
                                        jSONObject.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, "1.6.0.0");
                                        jSONObject.put("time_zone", g.j());
                                        jSONObject.put(CampaignEx.JSON_KEY_ST_TS, System.currentTimeMillis() / 1000);
                                        jSONObject.put("uuid", g.a());
                                        jSONObject.put("vendor", Build.MANUFACTURER);
                                        JSONObject jSONObjectA = k.a(jSONObject);
                                        this.f18803c = jSONObjectA;
                                        if (jSONObjectA != null) {
                                            this.f18802b.put("x-pgli18n", "4");
                                        } else {
                                            String strA = h.a();
                                            this.f18803c = new JSONObject(k.a(jSONObject, strA));
                                            this.f18802b.put("Salt", strA);
                                        }
                                        this.f18804d = SystemClock.elapsedRealtime();
                                        this.f18802b.put("sdk-version", PSSDK.getVersion());
                                        this.f18802b.put("os", "android");
                                        this.f18802b.put(Command.HTTP_HEADER_USER_AGENT, g.d());
                                        String strB = o.b();
                                        if (!TextUtils.isEmpty(strB)) {
                                            this.f18802b.put("accesstoken", strB);
                                        }
                                    } catch (Exception e2) {
                                        e.a("", e2);
                                    }
                                }
                                return this.f18802b;
                            }

                            @Override // com.bytedance.sdk.a.a.d
                            public final JSONObject a(JSONObject jSONObject) {
                                try {
                                    return new JSONObject(k.a(jSONObject.toString(), this.f18802b.get("Salt"), l.b().appId)).getJSONObject("data");
                                } catch (Exception e2) {
                                    throw new RuntimeException(e2);
                                }
                            }
                        });
                        f18798b = cVar;
                        cVar.f18101c = new com.bytedance.sdk.a.a.a() { // from class: com.bytedance.sdk.shortplay.a.d.a.2

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            private long f18805a;

                            @Override // com.bytedance.sdk.a.a.a
                            public final void a() {
                                this.f18805a = SystemClock.elapsedRealtime();
                            }

                            @Override // com.bytedance.sdk.a.a.a
                            public final void b() {
                                JSONObject unused = a.f18800d = null;
                                b(0, null);
                            }

                            private void b(int i7, String str) {
                                if (this.f18805a == 0) {
                                    return;
                                }
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("url", a.f18799c);
                                    jSONObject.put("duration", SystemClock.elapsedRealtime() - this.f18805a);
                                    this.f18805a = 0L;
                                    if (TextUtils.isEmpty(str)) {
                                        i7 = 0;
                                    } else {
                                        jSONObject.put("error_msg", str);
                                    }
                                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i7);
                                } catch (JSONException unused) {
                                }
                                com.bytedance.sdk.shortplay.a.d.a("request_monitor", jSONObject);
                            }

                            @Override // com.bytedance.sdk.a.a.a
                            public final void a(int i7, String str) {
                                b(i7, str);
                            }
                        };
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (TextUtils.isEmpty(o.b())) {
                o.a(new PSSDK.ActionResultListener() { // from class: com.bytedance.sdk.shortplay.a.d.a.3
                    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                    public final void onFail(PSSDK.ErrorInfo errorInfo) {
                    }

                    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                    public final void onSuccess() {
                        a.f18798b.a();
                    }
                });
            } else {
                f18798b.a();
            }
        }
        return f18798b;
    }

    public static String a(String str, String str2) {
        b bVar = a(l.a()).f18099a;
        return bVar == null ? str2 : bVar.a(str, str2);
    }

    public static boolean a(String str) {
        if (f18800d == null) {
            String strA = a("event_report_rate", "{\"request_monitor\":10}");
            if (!TextUtils.isEmpty(strA)) {
                try {
                    f18800d = new JSONObject(strA);
                } catch (Exception unused) {
                }
            }
        }
        if (f18800d == null) {
            f18800d = new JSONObject();
        }
        int iOptInt = f18800d.optInt(str, 100);
        return iOptInt >= 100 || f18797a.nextInt(100) + 1 <= iOptInt;
    }
}
