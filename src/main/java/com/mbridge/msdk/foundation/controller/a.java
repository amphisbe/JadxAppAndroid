package com.mbridge.msdk.foundation.controller;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.r;
import com.mbridge.msdk.foundation.tools.r0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.x0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f25128q = "c";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static HashMap<String, String> f25129r = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f25131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f25132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f25133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WeakReference<Activity> f25134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f25135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f25136g;
    private String j;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f25139l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private WeakReference<Context> f25141n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private JSONObject f25142o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f25130a = new r();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private JSONObject f25137h = new JSONObject();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f25138i = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ConcurrentHashMap<String, String> f25140m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f25143p = 0;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.a$a, reason: collision with other inner class name */
    public class RunnableC0209a implements Runnable {
        public RunnableC0209a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.same.report.crashreport.e.a(a.this.f25132c).a();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.same.report.crashreport.d.c();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a aVar = a.this;
                aVar.f25131b = (String) x0.a(aVar.f25132c, "sp_appId", "");
            } catch (Throwable th) {
                p0.b(a.f25128q, th.getMessage());
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a aVar = a.this;
                aVar.j = (String) x0.a(aVar.f25132c, "sp_appKey", "");
            } catch (Throwable th) {
                p0.b(a.f25128q, th.getMessage());
            }
        }
    }

    public interface e {
    }

    private void l() {
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.b.i() && com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                Object objA = x0.a(this.f25132c, MBridgeConstans.SP_GA_ID, "");
                Object objA2 = x0.a(this.f25132c, MBridgeConstans.SP_GA_ID_LIMIT, 0);
                if (objA instanceof String) {
                    String str = (String) objA;
                    if (TextUtils.isEmpty(str)) {
                        f.d();
                    } else {
                        f.a(str);
                    }
                    if (objA2 instanceof Integer) {
                        f.a(((Integer) objA2).intValue());
                    }
                }
            }
        } catch (Exception e2) {
            p0.b(f25128q, e2.getMessage());
        }
    }

    public abstract void a(e eVar);

    public void b(int i7) {
        this.f25139l = i7;
    }

    public void c(int i7) {
        this.f25143p = i7;
    }

    public Context d() {
        return this.f25132c;
    }

    public r e() {
        return this.f25130a;
    }

    public Context f() {
        WeakReference<Context> weakReference = this.f25141n;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public int g() {
        return this.f25136g;
    }

    public String h() {
        try {
            if (!TextUtils.isEmpty(this.f25133d)) {
                return this.f25133d;
            }
            Context context = this.f25132c;
            if (context == null) {
                return null;
            }
            String packageName = context.getPackageName();
            this.f25133d = packageName;
            return packageName;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String i() {
        if (!TextUtils.isEmpty(this.k)) {
            return this.k;
        }
        Context context = this.f25132c;
        if (context != null) {
            return (String) x0.a(context, "sp_wx_appKey", "");
        }
        return null;
    }

    public JSONObject j() {
        return this.f25142o;
    }

    public int k() {
        return this.f25143p;
    }

    public WeakReference<Activity> a() {
        return this.f25134e;
    }

    public void b(e eVar) {
        try {
            l0.C(this.f25132c);
            a(eVar);
            h.a(this.f25132c, this.f25131b);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                try {
                    try {
                        l0.d(this.f25132c.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled ? 1 : 2);
                    } catch (PackageManager.NameNotFoundException unused) {
                        l0.d(0);
                    }
                } catch (Throwable th) {
                    p0.b(f25128q, th.getMessage());
                }
            }
            try {
                g gVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
                if (gVarD == null) {
                    gVarD = h.b().a();
                }
                r rVarE = com.mbridge.msdk.foundation.controller.c.m().e();
                if (rVarE != null && rVarE.b() && gVarD != null && gVarD.E() == 1) {
                    com.mbridge.msdk.foundation.same.threadpool.a.c().post(new RunnableC0209a());
                }
                if (rVarE == null || !rVarE.a()) {
                    return;
                }
                com.mbridge.msdk.foundation.same.threadpool.a.c().post(new b());
            } catch (Throwable th2) {
                p0.b(f25128q, th2.getMessage());
            }
        } catch (Exception e2) {
            p0.b(f25128q, e2.getMessage());
        }
    }

    public void c(e eVar) {
        if (this.f25138i) {
            return;
        }
        l();
        try {
            JSONObject jSONObject = new JSONObject();
            this.f25142o = jSONObject;
            jSONObject.put("webgl", 0);
        } catch (JSONException e2) {
            p0.b(f25128q, e2.getMessage());
        }
        b(eVar);
    }

    public void d(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.k = str;
            Context context = this.f25132c;
            if (context != null) {
                x0.b(context, "sp_wx_appKey", str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void e(String str) {
        Context context;
        try {
            this.f25131b = str;
            if (TextUtils.isEmpty(str) || (context = this.f25132c) == null) {
                return;
            }
            x0.b(context, "sp_appId", str);
        } catch (Exception e2) {
            p0.b(f25128q, e2.getMessage());
        }
    }

    public void f(String str) {
        Context context;
        try {
            this.j = str;
            if (TextUtils.isEmpty(str) || (context = this.f25132c) == null) {
                return;
            }
            x0.b(context, "sp_appKey", str);
        } catch (Exception e2) {
            p0.b(f25128q, e2.getMessage());
        }
    }

    public void a(WeakReference<Activity> weakReference) {
        this.f25134e = weakReference;
    }

    public void a(Context context) {
        if (context instanceof Activity) {
            this.f25141n = new WeakReference<>(context);
        }
    }

    public void a(int i7) {
        this.f25136g = i7;
    }

    public BitmapDrawable a(String str, int i7) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = this.f25140m) == null || !concurrentHashMap.containsKey(str) || !r0.a().a("w_m_r_l", true)) {
            return null;
        }
        String str2 = this.f25140m.get(str);
        BitmapDrawable bitmapDrawableN = u0.n(str2);
        j.a(str, i7, TextUtils.isEmpty(str2) ? 2 : 1, TextUtils.isEmpty(str2) ? "get watermark failed" : bitmapDrawableN != null ? "" : "str to bitmap failed", bitmapDrawableN == null ? 2 : 1, str2);
        return bitmapDrawableN;
    }

    public String c() {
        try {
            if (!TextUtils.isEmpty(this.j)) {
                return this.j;
            }
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new d());
            return "";
        } catch (Throwable th) {
            p0.b(f25128q, th.getMessage());
            return "";
        }
    }

    public void a(JSONObject jSONObject) {
        this.f25142o = jSONObject;
    }

    public void a(String str) {
        try {
            if (this.f25140m != null && !TextUtils.isEmpty(str) && this.f25140m.containsKey(str)) {
                this.f25140m.remove(str);
            }
        } catch (Exception e2) {
            p0.b(f25128q, e2.getMessage());
        }
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f25133d = str;
    }

    public void a(String str, JSONObject jSONObject) {
        if (r0.a().a("w_m_r_l", true)) {
            try {
                if (this.f25137h == null) {
                    this.f25137h = jSONObject;
                } else if (jSONObject != null) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        this.f25137h.put(next, jSONObject.get(next));
                    }
                }
                if (this.f25137h.has(MBridgeConstans.EXTRA_KEY_WM)) {
                    if (this.f25140m == null) {
                        this.f25140m = new ConcurrentHashMap<>();
                    }
                    this.f25140m.put(str, this.f25137h.getString(MBridgeConstans.EXTRA_KEY_WM));
                }
            } catch (Exception e2) {
                p0.b(f25128q, e2.getMessage());
            }
        }
    }

    public String b() {
        try {
            if (!TextUtils.isEmpty(this.f25131b)) {
                return this.f25131b;
            }
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new c());
            return "";
        } catch (Exception e2) {
            p0.b(f25128q, e2.getMessage());
            return "";
        }
    }

    public void b(String str) {
        Context context;
        try {
            this.f25135f = str;
            if (TextUtils.isEmpty(str) || (context = this.f25132c) == null) {
                return;
            }
            x0.b(context, "applicationIds", str);
        } catch (Exception e2) {
            p0.b(f25128q, e2.getMessage());
        }
    }

    public void b(Context context) {
        this.f25132c = context;
    }
}
