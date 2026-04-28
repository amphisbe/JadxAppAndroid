package M4;

import A0.p;
import android.content.Context;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static g f5651u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f5657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class f5658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class f5659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class f5660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class f5661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f5662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Class f5663i;
    public final Method j;
    public final Method k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Method f5664l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Method f5665m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Method f5666n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Method f5667o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Method f5668p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final k f5669q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final CopyOnWriteArraySet f5670r = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f5649s = new d();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final AtomicBoolean f5650t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final AtomicBoolean f5652v = new AtomicBoolean(false);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ConcurrentHashMap f5653w = new ConcurrentHashMap();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final ConcurrentHashMap f5654x = new ConcurrentHashMap();

    public g(Context context, Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, k kVar) {
        this.f5655a = context;
        this.f5656b = obj;
        this.f5657c = cls;
        this.f5658d = cls2;
        this.f5659e = cls3;
        this.f5660f = cls4;
        this.f5661g = cls5;
        this.f5662h = cls6;
        this.f5663i = cls7;
        this.j = method;
        this.k = method2;
        this.f5664l = method3;
        this.f5665m = method4;
        this.f5666n = method5;
        this.f5667o = method6;
        this.f5668p = method7;
        this.f5669q = kVar;
    }

    public static final /* synthetic */ g a() {
        if (Y4.a.b(g.class)) {
            return null;
        }
        try {
            return f5651u;
        } catch (Throwable th) {
            Y4.a.a(g.class, th);
            return null;
        }
    }

    public final void b(H4.a querySkuRunnable) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter("inapp", "skuType");
            Intrinsics.checkNotNullParameter(querySkuRunnable, "querySkuRunnable");
            Object objS = l.s(this.f5658d, this.k, l.s(this.f5657c, this.j, this.f5656b, "inapp"), new Object[0]);
            List list = objS instanceof List ? (List) objS : null;
            if (list == null) {
                return;
            }
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object objS2 = l.s(this.f5659e, this.f5664l, it.next(), new Object[0]);
                    String str = objS2 instanceof String ? (String) objS2 : null;
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.has(InAppPurchaseMetaData.KEY_PRODUCT_ID)) {
                            String skuID = jSONObject.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                            arrayList.add(skuID);
                            ConcurrentHashMap concurrentHashMap = f5653w;
                            Intrinsics.checkNotNullExpressionValue(skuID, "skuID");
                            concurrentHashMap.put(skuID, jSONObject);
                        }
                    }
                }
                d(arrayList, querySkuRunnable);
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public final void c(H4.a queryPurchaseHistoryRunnable) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter("inapp", "skuType");
            Intrinsics.checkNotNullParameter(queryPurchaseHistoryRunnable, "queryPurchaseHistoryRunnable");
            p pVar = new p(14, this, queryPurchaseHistoryRunnable);
            Class cls = this.f5663i;
            if (Y4.a.b(this)) {
                return;
            }
            try {
                l.s(this.f5657c, this.f5668p, this.f5656b, "inapp", Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new f(this, pVar)));
            } catch (Throwable th) {
                Y4.a.a(this, th);
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
        }
    }

    public final void d(ArrayList arrayList, Runnable runnable) {
        Class cls = this.f5662h;
        if (Y4.a.b(this)) {
            return;
        }
        try {
            Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new f(this, runnable));
            l.s(this.f5657c, this.f5667o, this.f5656b, this.f5669q.a(arrayList), objNewProxyInstance);
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public final void e() {
        Method methodQ;
        Class cls = this.f5657c;
        if (Y4.a.b(this)) {
            return;
        }
        try {
            Class clsL = l.l("com.android.billingclient.api.BillingClientStateListener");
            if (clsL == null || (methodQ = l.q(cls, "startConnection", clsL)) == null) {
                return;
            }
            l.s(cls, methodQ, this.f5656b, Proxy.newProxyInstance(clsL.getClassLoader(), new Class[]{clsL}, new e(0)));
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }
}
