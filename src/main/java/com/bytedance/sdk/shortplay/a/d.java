package com.bytedance.sdk.shortplay.a;

import Pb.X;
import android.os.Build;
import androidx.annotation.Nullable;
import com.bytedance.applog.IAppLogInstance;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static IAppLogInstance f18777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static String f18778b;

    public interface a {
        JSONObject a();
    }

    public static /* synthetic */ String a(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ShortPlay.ShortPlayCategory shortPlayCategory = (ShortPlay.ShortPlayCategory) it.next();
            if (sb2.length() > 0) {
                sb2.append(",");
            }
            sb2.append(shortPlayCategory.id);
        }
        return sb2.toString();
    }

    public static /* synthetic */ String b(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ShortPlay.Tag tag = (ShortPlay.Tag) it.next();
            if (sb2.length() > 0) {
                sb2.append(",");
            }
            sb2.append(tag.id);
        }
        return sb2.toString();
    }

    public static void a(final int i7, final long j, final String str, i iVar) {
        a("player_stop", iVar, (ShortPlay) null, new a() { // from class: com.bytedance.sdk.shortplay.a.d.5
            @Override // com.bytedance.sdk.shortplay.a.d.a
            public final JSONObject a() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("reason", i7);
                    jSONObject.put("duration", j);
                    jSONObject.put("action_id", str);
                } catch (JSONException unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void a(final int i7, final String str, i iVar) {
        a("player_slide", iVar, (ShortPlay) null, new a() { // from class: com.bytedance.sdk.shortplay.a.d.6
            @Override // com.bytedance.sdk.shortplay.a.d.a
            public final JSONObject a() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("slide", i7);
                    jSONObject.put("action_id", str);
                } catch (JSONException unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void a(final X x3, final int i7, final String str) {
        a("request_server_error", (i) null, (ShortPlay) null, new a() { // from class: com.bytedance.sdk.shortplay.a.d.9
            @Override // com.bytedance.sdk.shortplay.a.d.a
            public final JSONObject a() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", x3.f6528a.f6504a.f6421i);
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i7);
                    jSONObject.put("error_msg", str);
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void a(final String str, @Nullable final i iVar, @Nullable ShortPlay shortPlay, @Nullable final a aVar) {
        if (com.bytedance.sdk.shortplay.a.d.a.a(str)) {
            if (shortPlay == null) {
                shortPlay = iVar != null ? iVar.f18878a : null;
            }
            final ShortPlay shortPlay2 = shortPlay;
            n.a(new n.a("log") { // from class: com.bytedance.sdk.shortplay.a.d.4
                @Override // java.lang.Runnable
                public final void run() {
                    a aVar2 = aVar;
                    JSONObject jSONObjectA = aVar2 != null ? aVar2.a() : null;
                    if (jSONObjectA == null) {
                        jSONObjectA = new JSONObject();
                    }
                    ShortPlay shortPlay3 = shortPlay2;
                    if (shortPlay3 != null) {
                        try {
                            jSONObjectA.put("category_id", d.a(shortPlay3.categories));
                            jSONObjectA.put("shortplay_id", shortPlay2.id);
                            jSONObjectA.put("shortplay_language", shortPlay2.language);
                            jSONObjectA.put("s_type", shortPlay2.sType);
                            jSONObjectA.put("tags", d.b(shortPlay2.tags));
                        } catch (JSONException unused) {
                        }
                    }
                    i iVar2 = iVar;
                    if (iVar2 != null) {
                        try {
                            jSONObjectA.put("shortplay_index", iVar2.f18879b.index);
                            jSONObjectA.put("vid", iVar.f18879b.vid);
                            jSONObjectA.put("country", iVar.f18879b.country);
                        } catch (JSONException unused2) {
                        }
                    }
                    try {
                        jSONObjectA.put("android_os_version_int", Build.VERSION.SDK_INT);
                        jSONObjectA.put(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, Build.VERSION.RELEASE);
                        jSONObjectA.put("conn_type", com.bytedance.sdk.shortplay.a.e.a.b());
                        jSONObjectA.put(MediaFormat.KEY_LANGUAGE, g.b());
                        jSONObjectA.put("device_model", Build.MODEL);
                        jSONObjectA.put("vendor", Build.MANUFACTURER);
                        jSONObjectA.put("os", "android");
                        jSONObjectA.put("site_id", l.b().appId);
                        jSONObjectA.put("vod_app_id", l.b().vodAppId);
                        jSONObjectA.put(TTVideoEngineInterface.PLAY_API_KEY_USERID, l.b().userId);
                        jSONObjectA.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, "1.6.0.0");
                        jSONObjectA.put("session_id", d.f18778b);
                        jSONObjectA.put("ua", g.d());
                        if (s.f19041b == null) {
                            s.f19041b = TTVideoEngine.getEngineVersion();
                        }
                        jSONObjectA.put("vod_engine_version", s.f19041b);
                        jSONObjectA.put("vod_device_id", TTVideoEngine.getDeviceID());
                        jSONObjectA.put("applog_did", g.a());
                        jSONObjectA.put("gaid", g.c());
                        if (!jSONObjectA.has("country")) {
                            jSONObjectA.put("country", g.f());
                        }
                        jSONObjectA.put("app_version", g.g());
                        jSONObjectA.put("event_id", UUID.randomUUID());
                    } catch (Exception unused3) {
                    }
                    d.f18777a.onEventV3(str, jSONObjectA);
                }
            });
        }
    }

    public static void a(String str, final JSONObject jSONObject) {
        a(str, (i) null, (ShortPlay) null, new a() { // from class: com.bytedance.sdk.shortplay.a.d.2
            @Override // com.bytedance.sdk.shortplay.a.d.a
            public final JSONObject a() {
                return jSONObject;
            }
        });
    }
}
