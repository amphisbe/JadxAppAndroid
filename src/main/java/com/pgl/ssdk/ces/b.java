package com.pgl.ssdk.ces;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.pgl.ssdk.a0;
import com.pgl.ssdk.b0;
import com.pgl.ssdk.c0;
import com.pgl.ssdk.d0;
import com.pgl.ssdk.e0;
import com.pgl.ssdk.f;
import com.pgl.ssdk.f0;
import com.pgl.ssdk.f1;
import com.pgl.ssdk.g0;
import com.pgl.ssdk.h0;
import com.pgl.ssdk.j0;
import com.pgl.ssdk.k0;
import com.pgl.ssdk.l0;
import com.pgl.ssdk.n0;
import com.pgl.ssdk.o0;
import com.pgl.ssdk.r0;
import com.pgl.ssdk.u;
import com.pgl.ssdk.v;
import com.pgl.ssdk.w;
import com.pgl.ssdk.w0;
import com.pgl.ssdk.x;
import com.pgl.ssdk.x0;
import com.pgl.ssdk.y;
import com.pgl.ssdk.y0;
import com.pgl.ssdk.z;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f30597a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f30598b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<String, Object> f30599c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f30600d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static w0.a f30601e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Context f30603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f30604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f30605i;
    private String j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f30608n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30602f = false;
    private String k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f30606l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f30607m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f30609o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f30610p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f30611q = true;

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            z.b(z.b());
        }
    }

    /* JADX INFO: renamed from: com.pgl.ssdk.ces.b$b, reason: collision with other inner class name */
    public class RunnableC0307b implements Runnable {
        public RunnableC0307b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f.c();
            } catch (Throwable unused) {
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.a(b.this.f30603g).a();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b0.b(b.this.f30603g);
        }
    }

    private b(Context context, String str) {
        this.f30603g = context;
        this.f30604h = str;
    }

    public static b a(Context context, String str, int i7, int i9, String str2) {
        if (f30597a == null) {
            synchronized (b.class) {
                try {
                    if (f30597a == null) {
                        if (context == null) {
                            context = b0.a().getApplicationContext();
                        }
                        if (context == null) {
                            f30600d = 4;
                            return null;
                        }
                        a(i7);
                        w0.a aVarB = w0.b(context, "nms");
                        if (aVarB != null) {
                            f30600d = aVarB.f30728a;
                            f30601e = aVarB;
                            return null;
                        }
                        b bVar = new b(context, str);
                        f30597a = bVar;
                        bVar.f30605i = i9;
                        f30597a.j = str2;
                        f30597a.b(context);
                        f30597a.d(a(context));
                        z.c(context);
                        f30600d = 0;
                        r0.b(new a());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f30597a;
    }

    private void b(Context context) {
        if (context == null || f30598b) {
            return;
        }
        try {
            com.pgl.ssdk.ces.a.meta(101, null, "1");
            com.pgl.ssdk.ces.a.meta(102, null, this.f30604h);
            com.pgl.ssdk.ces.a.meta(114, null, Integer.valueOf(this.f30605i));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(b0.h(context));
            com.pgl.ssdk.ces.a.meta(105, null, sb2.toString());
            com.pgl.ssdk.ces.a.meta(152, null, b0.i(context));
            com.pgl.ssdk.ces.a.meta(153, null, b0.d(context));
            com.pgl.ssdk.ces.a.meta(106, null, b0.f(context));
            com.pgl.ssdk.ces.a.meta(107, null, b0.e(context));
            com.pgl.ssdk.ces.a.meta(108, null, b0.c(context));
            com.pgl.ssdk.ces.a.meta(109, null, b0.d());
            com.pgl.ssdk.ces.a.meta(110, null, b0.c());
            com.pgl.ssdk.ces.a.meta(115, null, this.j);
            f30598b = true;
        } catch (Throwable unused) {
        }
    }

    public static String c() {
        if (h() != null) {
            return h().f30604h;
        }
        return null;
    }

    public static String d() {
        if (h() != null) {
            return h().k;
        }
        return null;
    }

    public static String f() {
        b bVarH = h();
        if (bVarH == null || !bVarH.f30607m || TextUtils.isEmpty(bVarH.f30606l)) {
            return null;
        }
        return bVarH.f30606l;
    }

    public static int g() {
        return f30600d;
    }

    public static b h() {
        return f30597a;
    }

    public static w0.a i() {
        return f30601e;
    }

    public long e() {
        return z.a(this.f30603g);
    }

    public String j() {
        return z.c();
    }

    public String k() {
        return f1.a();
    }

    public void l() {
        this.f30609o = true;
        f1.a(this.f30603g, this.f30604h);
        a("Start", (Map<String, Object>) null);
    }

    private void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f30608n = str;
        com.pgl.ssdk.ces.a.meta(104, null, str);
    }

    public synchronized void c(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f30606l)) {
            com.pgl.ssdk.ces.a.meta(111, null, str);
            this.f30606l = str;
            f1.b();
        }
    }

    public synchronized void b(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.k)) {
            this.k = str;
            com.pgl.ssdk.ces.a.meta(103, null, str);
            f1.b();
        }
    }

    public void b() {
        r0.b(new d());
    }

    private static String a(Context context) {
        String strA = x0.a(context, "iid");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String string = UUID.randomUUID().toString();
        x0.b(context, "iid", string);
        return string;
    }

    public static void a(int i7) {
        n0.a(i7);
    }

    public void a(String str, String str2, String str3, String str4) {
        b(str2);
        c(str4);
        try {
            l();
        } catch (Throwable unused) {
        }
    }

    public Map<String, String> a(String str, byte[] bArr) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        String str2 = (String) com.pgl.ssdk.ces.a.meta(224, this.f30603g, new Object[]{str, bArr});
        if (!TextUtils.isEmpty(str2)) {
            map.put("X-Armors", str2);
        }
        return map;
    }

    public void a(String str, Map<String, Object> map) {
        try {
            long j = "Start".equals(str) ? 10000L : 0L;
            Handler handlerB = r0.b();
            if (handlerB != null) {
                handlerB.postDelayed(new o0(this.f30603g, 222, new Object[]{str, map}), j);
                if (this.f30611q && "Start".equals(str)) {
                    handlerB.postDelayed(new RunnableC0307b(), j * 2);
                }
            }
            a();
            z.a();
        } catch (Throwable unused) {
        }
    }

    public Object a(int i7, Object obj) {
        Object objB;
        if (i7 == 123) {
            objB = f0.a(this.f30603g);
        } else if (i7 == 121) {
            objB = d0.a();
        } else if (i7 == 122) {
            objB = d0.b();
        } else if (i7 == 126) {
            objB = d0.b(this.f30603g);
        } else if (i7 == 128) {
            objB = d0.c(this.f30603g);
        } else if (i7 == 120) {
            objB = c0.c();
        } else if (i7 == 124) {
            objB = g0.c(this.f30603g);
        } else if (i7 == 130) {
            objB = g0.a(this.f30603g);
        } else if (i7 == 145) {
            objB = h0.c(this.f30603g);
        } else if (i7 == 125) {
            objB = g0.b(this.f30603g);
        } else if (i7 == 129) {
            objB = e0.f(this.f30603g);
        } else if (i7 == 141) {
            objB = e0.e(this.f30603g);
        } else if (i7 == 134) {
            objB = k0.a(this.f30603g).b();
        } else if (i7 == 140) {
            objB = l0.a(this.f30603g).e();
        } else if (i7 == 144) {
            objB = l0.a(this.f30603g).d();
        } else if (i7 == 133) {
            objB = a(obj);
        } else {
            if (i7 == 135) {
                return v.f();
            }
            if (i7 == 201) {
                objB = d0.a(this.f30603g);
            } else if (i7 == 202) {
                objB = d0.c();
            } else {
                if (i7 == 236) {
                    return y0.a((String) obj);
                }
                if (i7 == 142) {
                    objB = b0.g(this.f30603g);
                } else if (i7 == 143) {
                    objB = h0.a(this.f30603g);
                } else {
                    if (i7 == 146) {
                        try {
                            return v.b();
                        } catch (Throwable unused) {
                            return null;
                        }
                    }
                    if (i7 == 147) {
                        objB = Boolean.valueOf(b0.j(this.f30603g));
                    } else if (i7 == 148) {
                        objB = u.b(this.f30603g);
                    } else if (i7 == 149) {
                        objB = w.a(this.f30603g);
                    } else if (i7 == 150) {
                        objB = Integer.valueOf(x.a());
                    } else if (i7 == 151) {
                        objB = w.c();
                    } else if (i7 == 161) {
                        objB = Boolean.valueOf(v.g());
                    } else if (i7 == 163) {
                        objB = j0.a();
                    } else if (i7 == 169) {
                        objB = Boolean.valueOf(a0.a(this.f30603g));
                    } else if (i7 == 170) {
                        objB = Integer.valueOf(y.b((String) obj));
                    } else if (i7 == 203) {
                        objB = b0.b();
                    } else if (i7 == 205) {
                        objB = Integer.valueOf(b0.k(this.f30603g));
                    } else if (i7 == 204) {
                        objB = Integer.valueOf(e0.a(this.f30603g));
                    } else {
                        if (i7 != 206) {
                            return null;
                        }
                        objB = h0.b(this.f30603g);
                    }
                }
            }
        }
        return objB;
    }

    public void a(MotionEvent motionEvent) {
        y.a(motionEvent, this.f30603g);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(java.util.Map<java.lang.String, java.lang.Object> r10) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.ces.b.a(java.util.Map):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.ces.b.a(java.lang.String):void");
    }

    private String a(Object obj) {
        Map<String, Object> map;
        if (!(obj instanceof String) || !"Start".equals((String) obj) || (map = f30599c) == null || map.isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        try {
            return new JSONObject(f30599c).toString();
        } catch (Exception unused) {
            return JsonUtils.EMPTY_JSON;
        }
    }

    public void a() {
        r0.b(new c());
    }
}
