package com.facebook.internal;

import B.RunnableC0324a;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.kuaishou.weapon.p0.bg;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f19744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f19745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f19746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Long f19747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static A4.i f19748e;

    static {
        Reflection.getOrCreateKotlinClass(v.class).getSimpleName();
        f19744a = new AtomicBoolean(false);
        f19745b = new ConcurrentLinkedQueue();
        f19746c = new ConcurrentHashMap();
    }

    public static JSONObject a() {
        Bundle bundleH = AbstractC3879d.h("platform", "android");
        com.facebook.v vVar = com.facebook.v.f19952a;
        bundleH.putString(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, "17.0.1");
        bundleH.putString("fields", "gatekeepers");
        String str = com.facebook.C.j;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        com.facebook.C cK = Rb.c.K(null, com.applovin.impl.N.m("app/%s", "java.lang.String.format(format, *args)", 1, new Object[]{"mobile_sdk_gk"}), null);
        Intrinsics.checkNotNullParameter(bundleH, "<set-?>");
        cK.f19389d = bundleH;
        JSONObject jSONObject = cK.c().f19418d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static final boolean b(String name, String appId, boolean z3) {
        HashMap map;
        Boolean bool;
        Intrinsics.checkNotNullParameter(name, "name");
        ArrayList<U4.a> arrayList = null;
        c(null);
        ConcurrentHashMap concurrentHashMap = f19746c;
        if (concurrentHashMap.containsKey(appId)) {
            A4.i iVar = f19748e;
            if (iVar != null) {
                Intrinsics.checkNotNullParameter(appId, "appId");
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) ((ConcurrentHashMap) iVar.f153b).get(appId);
                if (concurrentHashMap2 != null) {
                    arrayList = new ArrayList(concurrentHashMap2.size());
                    Iterator it = concurrentHashMap2.entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList.add((U4.a) ((Map.Entry) it.next()).getValue());
                    }
                }
            }
            if (arrayList != null) {
                map = new HashMap();
                for (U4.a aVar : arrayList) {
                    map.put(aVar.f7771a, Boolean.valueOf(aVar.f7772b));
                }
            } else {
                HashMap map2 = new HashMap();
                JSONObject jSONObject = (JSONObject) concurrentHashMap.get(appId);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map2.put(key, Boolean.valueOf(jSONObject.optBoolean(key)));
                }
                A4.i iVar2 = f19748e;
                if (iVar2 == null) {
                    iVar2 = new A4.i(28);
                }
                ArrayList<U4.a> gateKeeperList = new ArrayList(map2.size());
                for (Map.Entry entry : map2.entrySet()) {
                    gateKeeperList.add(new U4.a((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(gateKeeperList, "gateKeeperList");
                ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
                for (U4.a aVar2 : gateKeeperList) {
                    concurrentHashMap3.put(aVar2.f7771a, aVar2);
                }
                ((ConcurrentHashMap) iVar2.f153b).put(appId, concurrentHashMap3);
                f19748e = iVar2;
                map = map2;
            }
        } else {
            map = new HashMap();
        }
        return (map.containsKey(name) && (bool = (Boolean) map.get(name)) != null) ? bool.booleanValue() : z3;
    }

    public static final synchronized void c(C3011s c3011s) {
        if (c3011s != null) {
            try {
                f19745b.add(c3011s);
            } catch (Throwable th) {
                throw th;
            }
        }
        String strB = com.facebook.v.b();
        Long l9 = f19747d;
        if (l9 != null && System.currentTimeMillis() - l9.longValue() < bg.f21111s && f19746c.containsKey(strB)) {
            e();
            return;
        }
        Context contextA = com.facebook.v.a();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{strB}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        JSONObject jSONObject = null;
        String string = contextA.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(str, null);
        if (!L.D(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException unused) {
                com.facebook.v vVar = com.facebook.v.f19952a;
            }
            if (jSONObject != null) {
                d(strB, jSONObject);
            }
        }
        Executor executorC = com.facebook.v.c();
        if (f19744a.compareAndSet(false, true)) {
            executorC.execute(new u(strB, contextA, str));
        }
    }

    public static final synchronized JSONObject d(String applicationId, JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            jSONObject2 = (JSONObject) f19746c.get(applicationId);
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            int i7 = 0;
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray == null ? null : jSONArrayOptJSONArray.optJSONObject(0);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("gatekeepers");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            int length = jSONArrayOptJSONArray2.length();
            if (length > 0) {
                while (true) {
                    int i9 = i7 + 1;
                    try {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i7);
                        jSONObject2.put(jSONObject3.getString("key"), jSONObject3.getBoolean(AppMeasurementSdk.ConditionalUserProperty.VALUE));
                    } catch (JSONException unused) {
                        com.facebook.v vVar = com.facebook.v.f19952a;
                    }
                    if (i9 >= length) {
                        break;
                    }
                    i7 = i9;
                }
            }
            f19746c.put(applicationId, jSONObject2);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject2;
    }

    public static void e() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = f19745b;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            C3011s c3011s = (C3011s) concurrentLinkedQueue.poll();
            if (c3011s != null) {
                handler.post(new RunnableC0324a(c3011s, 26));
            }
        }
    }
}
