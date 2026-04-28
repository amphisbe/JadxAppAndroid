package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.q4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d5 extends w4 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static JSONObject f13796l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f13797m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map f13798n = Z1.a.s();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f13799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final MaxAdFormat f13800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f13801i;
    private final Context j;
    private final b k;

    public interface b {
        void a(JSONArray jSONArray);
    }

    public static class c implements q4.a, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f13802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f13803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f13804c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final AtomicBoolean f13805d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Collection f13806e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final com.applovin.impl.sdk.k f13807f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final com.applovin.impl.sdk.o f13808g;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f13805d.compareAndSet(false, true)) {
                a();
            }
        }

        private c(int i7, b bVar, com.applovin.impl.sdk.k kVar) {
            this.f13804c = i7;
            this.f13802a = bVar;
            this.f13807f = kVar;
            this.f13808g = kVar.O();
            this.f13803b = new Object();
            this.f13806e = new ArrayList(i7);
            this.f13805d = new AtomicBoolean();
        }

        @Override // com.applovin.impl.q4.a
        public void a(q4 q4Var) {
            boolean z3;
            synchronized (this.f13803b) {
                this.f13806e.add(q4Var);
                int i7 = this.f13804c - 1;
                this.f13804c = i7;
                z3 = i7 < 1;
            }
            if (z3 && this.f13805d.compareAndSet(false, true)) {
                if (a7.h() && ((Boolean) this.f13807f.a(l4.f14355N)).booleanValue()) {
                    this.f13807f.q0().a((w4) new f6(this.f13807f, "handleSignalCollectionCompleted", new M(this, 0)), r5.b.MEDIATION);
                } else {
                    a();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            ArrayList<q4> arrayList;
            synchronized (this.f13803b) {
                arrayList = new ArrayList(this.f13806e);
            }
            JSONArray jSONArray = new JSONArray();
            for (q4 q4Var : arrayList) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    r4 r4VarF = q4Var.f();
                    jSONObject.put("name", r4VarF.c());
                    jSONObject.put("class", r4VarF.b());
                    jSONObject.put("adapter_version", q4Var.a());
                    jSONObject.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, q4Var.d());
                    JSONObject jSONObject2 = new JSONObject();
                    MaxError maxErrorC = q4Var.c();
                    if (maxErrorC != null) {
                        jSONObject2.put("error_message", maxErrorC.getMessage());
                    } else {
                        jSONObject2.put("signal", q4Var.e());
                    }
                    jSONObject2.put("signal_collection_time_ms", q4Var.b());
                    jSONObject2.put("is_cached", q4Var.g());
                    jSONObject.put("data", jSONObject2);
                    jSONArray.put(jSONObject);
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f13808g.a("TaskCollectSignals", "Collected signal from " + r4VarF);
                    }
                } catch (JSONException e2) {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f13808g.a("TaskCollectSignals", "Failed to create signal data", e2);
                    }
                    this.f13807f.E().a("TaskCollectSignals", "createSignalsData", e2);
                }
            }
            a(jSONArray);
        }

        private void a(JSONArray jSONArray) {
            b bVar = this.f13802a;
            if (bVar != null) {
                bVar.a(jSONArray);
            }
        }
    }

    public d5(String str, MaxAdFormat maxAdFormat, Map map, Context context, com.applovin.impl.sdk.k kVar, b bVar) {
        super("TaskCollectSignals", kVar);
        this.f13799g = str;
        this.f13800h = maxAdFormat;
        this.f13801i = map;
        this.j = context;
        this.k = bVar;
    }

    private void a(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        c cVar = new c(jSONArray.length(), this.k, this.f16225a);
        this.f16225a.q0().a(new f6(this.f16225a, "timeoutCollectSignal", cVar), r5.b.TIMEOUT, ((Long) this.f16225a.a(g3.f13969T6)).longValue());
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            a(new r4(this.f13801i, jSONArray.getJSONObject(i7), jSONObject, this.f16225a), cVar);
        }
    }

    private void b(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        Set set = (Set) f13798n.get(this.f13799g);
        if (set == null || set.isEmpty()) {
            a("No signal providers found for ad unit: " + this.f13799g, (Throwable) null);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i7);
            if (set.contains(JsonUtils.getString(jSONObject2, "name", null))) {
                jSONArray2.put(jSONObject2);
            }
        }
        a(jSONArray2, jSONObject);
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray;
        try {
            synchronized (f13797m) {
                jSONArray = JsonUtils.getJSONArray(f13796l, "signal_providers", null);
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                if (f13798n.size() > 0) {
                    b(jSONArray, f13796l);
                    return;
                } else {
                    a(jSONArray, f13796l);
                    return;
                }
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.k(this.f16226b, "Unable to find cached signal providers, fetching signal providers from SharedPreferences.");
            }
            JSONObject jSONObject = new JSONObject((String) this.f16225a.a(n4.f15092D, JsonUtils.EMPTY_JSON));
            JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "signal_providers", null);
            if (jSONArray2 != null && jSONArray2.length() != 0) {
                if (f13798n.size() > 0) {
                    b(jSONArray2, jSONObject);
                    return;
                } else {
                    a(jSONArray2, jSONObject);
                    return;
                }
            }
            a("No signal providers found", (Throwable) null);
        } catch (InterruptedException e2) {
            a("Failed to wait for signals", e2);
            this.f16225a.E().a("TaskCollectSignals", "waitForSignals", e2);
        } catch (JSONException e10) {
            a("Failed to parse signals JSON", e10);
            this.f16225a.E().a("TaskCollectSignals", "parseSignalsJSON", e10);
        } catch (Throwable th) {
            a("Failed to collect signals", th);
            this.f16225a.E().a("TaskCollectSignals", "collectSignals", th);
        }
    }

    private void a(r4 r4Var, q4.a aVar) {
        if (r4Var.r()) {
            AppLovinSdkUtils.runOnUiThread(new F0.F(11, this, r4Var, aVar));
        } else {
            this.f16225a.X().collectSignal(this.f13799g, this.f13800h, r4Var, this.j, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(r4 r4Var, q4.a aVar) {
        this.f16225a.X().collectSignal(this.f13799g, this.f13800h, r4Var, this.j, aVar);
    }

    private void a(String str, Throwable th) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "No signals collected: " + str, th);
        }
        b bVar = this.k;
        if (bVar != null) {
            bVar.a(new JSONArray());
        }
    }

    public static void a(JSONObject jSONObject) {
        synchronized (f13797m) {
            f13796l = jSONObject;
        }
    }

    public static void a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        try {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "ad_unit_signal_providers", (JSONObject) null);
            if (jSONObject2 != null) {
                for (String str : JsonUtils.toList(jSONObject2.names())) {
                    f13798n.put(str, new HashSet(JsonUtils.getList(jSONObject2, str, null)));
                }
            }
        } catch (JSONException e2) {
            com.applovin.impl.sdk.o.c("TaskCollectSignals", "Failed to parse ad unit signal providers for JSON object: " + jSONObject, e2);
            kVar.E().a("TaskCollectSignals", "parseAdUnitSignalProvidersJSON", e2);
        }
    }
}
