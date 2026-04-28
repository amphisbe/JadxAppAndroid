package com.apm.insight.runtime.a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f13223a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f13224b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f13225c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f13226d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f13227e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f13228f = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static volatile b f13229z;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f13231B;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Application f13232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f13233h;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f13237n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f13238o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f13239p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f13240q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f13241r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f13242s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f13243t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f13244u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f13245v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f13246w;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<String> f13234i = new ArrayList();
    private List<Long> j = new ArrayList();
    private List<String> k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<Long> f13235l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private LinkedList<a> f13236m = new LinkedList<>();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f13247x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f13248y = -1;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f13230A = 50;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f13250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f13251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f13252c;

        public a(String str, String str2, long j) {
            this.f13251b = str2;
            this.f13252c = j;
            this.f13250a = str;
        }

        public final String toString() {
            return com.apm.insight.l.b.a().format(new Date(this.f13252c)) + " : " + this.f13250a + ' ' + this.f13251b;
        }
    }

    private b(Application application) {
        this.f13233h = application;
        this.f13232g = application;
        if (application != null) {
            try {
                this.f13232g.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.apm.insight.runtime.a.b.1
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                        b.this.f13237n = activity.getClass().getName();
                        b.this.f13238o = System.currentTimeMillis();
                        boolean unused = b.f13224b = bundle != null;
                        boolean unused2 = b.f13225c = true;
                        b.this.f13234i.add(b.this.f13237n);
                        b.this.j.add(Long.valueOf(b.this.f13238o));
                        b bVar = b.this;
                        b.a(bVar, bVar.f13237n, b.this.f13238o, "onCreate");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity) {
                        String name = activity.getClass().getName();
                        int iIndexOf = b.this.f13234i.indexOf(name);
                        if (iIndexOf >= 0 && iIndexOf < b.this.f13234i.size()) {
                            b.this.f13234i.remove(iIndexOf);
                            b.this.j.remove(iIndexOf);
                        }
                        b.this.k.add(name);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        b.this.f13235l.add(Long.valueOf(jCurrentTimeMillis));
                        b.a(b.this, name, jCurrentTimeMillis, "onDestroy");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity) {
                        b.this.f13243t = activity.getClass().getName();
                        b.this.f13244u = System.currentTimeMillis();
                        b.l(b.this);
                        if (b.this.f13231B == 0) {
                            b.this.f13247x = false;
                            boolean unused = b.f13225c = false;
                            b.this.f13248y = SystemClock.uptimeMillis();
                        } else if (b.this.f13231B < 0) {
                            b.n(b.this);
                            b.this.f13247x = false;
                            boolean unused2 = b.f13225c = false;
                            b.this.f13248y = SystemClock.uptimeMillis();
                        }
                        b bVar = b.this;
                        b.a(bVar, bVar.f13243t, b.this.f13244u, "onPause");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity) {
                        b.this.f13241r = activity.getClass().getName();
                        b.this.f13242s = System.currentTimeMillis();
                        b.g(b.this);
                        if (!b.this.f13247x) {
                            if (b.f13223a) {
                                b.k();
                                int unused = b.f13226d = 1;
                                long unused2 = b.f13228f = b.this.f13242s;
                            }
                            if (!b.this.f13241r.equals(b.this.f13243t)) {
                                return;
                            }
                            if (b.f13225c && !b.f13224b) {
                                int unused3 = b.f13226d = 4;
                                long unused4 = b.f13228f = b.this.f13242s;
                                return;
                            } else if (!b.f13225c) {
                                int unused5 = b.f13226d = 3;
                                long unused6 = b.f13228f = b.this.f13242s;
                                return;
                            }
                        }
                        b.this.f13247x = true;
                        b bVar = b.this;
                        b.a(bVar, bVar.f13241r, b.this.f13242s, "onResume");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity) {
                        b.this.f13239p = activity.getClass().getName();
                        b.this.f13240q = System.currentTimeMillis();
                        b bVar = b.this;
                        b.a(bVar, bVar.f13239p, b.this.f13240q, "onStart");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity) {
                        b.this.f13245v = activity.getClass().getName();
                        b.this.f13246w = System.currentTimeMillis();
                        b bVar = b.this;
                        b.a(bVar, bVar.f13245v, b.this.f13246w, "onStop");
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    public static /* synthetic */ int g(b bVar) {
        int i7 = bVar.f13231B;
        bVar.f13231B = i7 + 1;
        return i7;
    }

    public static /* synthetic */ int l(b bVar) {
        int i7 = bVar.f13231B;
        bVar.f13231B = i7 - 1;
        return i7;
    }

    public static /* synthetic */ int n(b bVar) {
        bVar.f13231B = 0;
        return 0;
    }

    public static /* synthetic */ boolean k() {
        f13223a = false;
        return false;
    }

    private JSONArray n() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f13234i;
        if (list != null && !list.isEmpty()) {
            for (int i7 = 0; i7 < this.f13234i.size(); i7++) {
                try {
                    jSONArray.put(a(this.f13234i.get(i7), this.j.get(i7).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    private JSONArray o() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.k;
        if (list != null && !list.isEmpty()) {
            for (int i7 = 0; i7 < this.k.size(); i7++) {
                try {
                    jSONArray.put(a(this.k.get(i7), this.f13235l.get(i7).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    public final JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        if (com.apm.insight.e.w()) {
            try {
                jSONObject.put("last_create_activity", a(this.f13237n, this.f13238o));
                jSONObject.put("last_start_activity", a(this.f13239p, this.f13240q));
                jSONObject.put("last_resume_activity", a(this.f13241r, this.f13242s));
                jSONObject.put("last_pause_activity", a(this.f13243t, this.f13244u));
                jSONObject.put("last_stop_activity", a(this.f13245v, this.f13246w));
                jSONObject.put("alive_activities", n());
                jSONObject.put("finish_activities", o());
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    public final String h() {
        return String.valueOf(this.f13241r);
    }

    public final JSONArray i() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = new ArrayList(this.f13236m).iterator();
        while (it.hasNext()) {
            jSONArray.put(((a) it.next()).toString());
        }
        return jSONArray;
    }

    public final boolean f() {
        return this.f13247x;
    }

    public static long c() {
        return f13228f;
    }

    public static b d() {
        if (f13229z == null) {
            synchronized (b.class) {
                try {
                    if (f13229z == null) {
                        f13229z = new b(com.apm.insight.e.h());
                    }
                } finally {
                }
            }
        }
        return f13229z;
    }

    public final long e() {
        return SystemClock.uptimeMillis() - this.f13248y;
    }

    public static int b() {
        int i7 = f13226d;
        return i7 == 1 ? f13227e ? 2 : 1 : i7;
    }

    public static void a() {
        f13227e = true;
    }

    private static JSONObject a(String str, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("time", j);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static /* synthetic */ void a(b bVar, String str, long j, String str2) {
        a aVar;
        if (com.apm.insight.e.w()) {
            try {
                if (bVar.f13236m.size() >= bVar.f13230A) {
                    aVar = bVar.f13236m.poll();
                    if (aVar != null) {
                        bVar.f13236m.add(aVar);
                    }
                } else {
                    aVar = null;
                }
                if (aVar == null) {
                    aVar = new a(str, str2, j);
                    bVar.f13236m.add(aVar);
                }
                aVar.f13251b = str2;
                aVar.f13250a = str;
                aVar.f13252c = j;
            } catch (Throwable unused) {
            }
        }
    }
}
