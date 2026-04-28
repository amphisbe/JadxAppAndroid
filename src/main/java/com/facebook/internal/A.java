package com.facebook.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f19612a = new A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f19613b = K9.p.f0("supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting", "protected_mode_rules", "auto_log_app_events_default", "auto_log_app_events_enabled");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f19614c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReference f19615d = new AtomicReference(z.f19769a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f19616e = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f19617f;

    public static JSONObject a() {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f19613b);
        bundle.putString("fields", TextUtils.join(",", arrayList));
        String str = com.facebook.C.j;
        com.facebook.C cK = Rb.c.K(null, MBridgeConstans.DYNAMIC_VIEW_WX_APP, null);
        cK.f19394i = true;
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        cK.f19389d = bundle;
        JSONObject jSONObject = cK.c().f19418d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static final x b(String str) {
        return (x) f19614c.get(str);
    }

    public static final HashMap c() {
        JSONObject jSONObject;
        Context contextA = com.facebook.v.a();
        String strB = com.facebook.v.b();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = contextA.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0).getString(com.applovin.impl.N.m("com.facebook.internal.APP_SETTINGS.%s", "java.lang.String.format(format, *args)", 1, new Object[]{strB}), null);
        if (!L.D(string)) {
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException unused) {
                com.facebook.v vVar = com.facebook.v.f19952a;
                jSONObject = null;
            }
            if (jSONObject != null) {
                return f(jSONObject);
            }
        }
        return null;
    }

    public static final void d() {
        Context contextA = com.facebook.v.a();
        String strB = com.facebook.v.b();
        boolean zD = L.D(strB);
        z zVar = z.f19772d;
        A a3 = f19612a;
        AtomicReference atomicReference = f19615d;
        if (zD) {
            atomicReference.set(zVar);
            a3.g();
            return;
        }
        if (f19614c.containsKey(strB)) {
            atomicReference.set(z.f19771c);
            a3.g();
            return;
        }
        z zVar2 = z.f19769a;
        z zVar3 = z.f19770b;
        while (true) {
            if (atomicReference.compareAndSet(zVar2, zVar3)) {
                break;
            }
            if (atomicReference.get() != zVar2) {
                while (!atomicReference.compareAndSet(zVar, zVar3)) {
                    if (atomicReference.get() != zVar) {
                        a3.g();
                        return;
                    }
                }
            }
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        com.facebook.v.c().execute(new u(contextA, com.applovin.impl.N.m("com.facebook.internal.APP_SETTINGS.%s", "java.lang.String.format(format, *args)", 1, new Object[]{strB}), strB));
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x022a A[LOOP:1: B:61:0x0155->B:103:0x022a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0236 A[EDGE_INSN: B:133:0x0236->B:104:0x0236 BREAK  A[LOOP:1: B:61:0x0155->B:103:0x022a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.facebook.internal.x e(java.lang.String r40, org.json.JSONObject r41) {
        /*
            Method dump skipped, instruction units count: 732
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.A.e(java.lang.String, org.json.JSONObject):com.facebook.internal.x");
    }

    public static HashMap f(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (!jSONObject.isNull("auto_log_app_events_default")) {
            try {
                map.put("auto_log_app_events_default", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_default")));
            } catch (JSONException unused) {
                com.facebook.v vVar = com.facebook.v.f19952a;
            }
        }
        if (!jSONObject.isNull("auto_log_app_events_enabled")) {
            try {
                map.put("auto_log_app_events_enabled", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_enabled")));
            } catch (JSONException unused2) {
                com.facebook.v vVar2 = com.facebook.v.f19952a;
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public static final x h(String applicationId, boolean z3) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        if (!z3) {
            ConcurrentHashMap concurrentHashMap = f19614c;
            if (concurrentHashMap.containsKey(applicationId)) {
                return (x) concurrentHashMap.get(applicationId);
            }
        }
        A a3 = f19612a;
        x xVarE = e(applicationId, a());
        if (Intrinsics.areEqual(applicationId, com.facebook.v.b())) {
            f19615d.set(z.f19771c);
            a3.g();
        }
        return xVarE;
    }

    public final synchronized void g() {
        z zVar = (z) f19615d.get();
        if (z.f19769a != zVar && z.f19770b != zVar) {
            x xVar = (x) f19614c.get(com.facebook.v.b());
            Handler handler = new Handler(Looper.getMainLooper());
            if (z.f19772d == zVar) {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = f19616e;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    } else {
                        handler.post(new y((com.facebook.appevents.m) concurrentLinkedQueue.poll()));
                    }
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = f19616e;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    } else {
                        handler.post(new y((com.facebook.appevents.m) concurrentLinkedQueue2.poll(), xVar));
                    }
                }
            }
        }
    }
}
