package com.applovin.impl.mediation;

import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.EnumC1097h;
import com.applovin.impl.a7;
import com.applovin.impl.d5;
import com.applovin.impl.g3;
import com.applovin.impl.j5;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.q2;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w4;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f14869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f14870b = new HashMap(4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f14871c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f14872d = new HashMap(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f14873e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f14874f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f14875g = new Object();

    public class a implements d5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f14876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f14877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f14878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ MaxAdFormat f14879d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Map f14880e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Map f14881f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Context f14882g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ a.InterfaceC0025a f14883h;

        public a(long j, Map map, String str, MaxAdFormat maxAdFormat, Map map2, Map map3, Context context, a.InterfaceC0025a interfaceC0025a) {
            this.f14876a = j;
            this.f14877b = map;
            this.f14878c = str;
            this.f14879d = maxAdFormat;
            this.f14880e = map2;
            this.f14881f = map3;
            this.f14882g = context;
            this.f14883h = interfaceC0025a;
        }

        @Override // com.applovin.impl.d5.b
        public void a(JSONArray jSONArray) {
            this.f14877b.put("sct_ms", Long.valueOf(SystemClock.elapsedRealtime() - this.f14876a));
            this.f14877b.put("calfc", Integer.valueOf(d.this.b(this.f14878c)));
            j5 j5Var = new j5(this.f14878c, this.f14879d, this.f14880e, this.f14881f, this.f14877b, jSONArray, this.f14882g, d.this.f14869a, this.f14883h);
            if (((Boolean) d.this.f14869a.a(g3.f13957L7)).booleanValue()) {
                d.this.f14869a.q0().a((w4) j5Var, r5.b.MEDIATION);
            } else {
                d.this.f14869a.q0().a(j5Var);
            }
        }
    }

    public static class b implements a.InterfaceC0025a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.applovin.impl.sdk.k f14885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakReference f14886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d f14887c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f14888d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final MaxAdFormat f14889e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Map f14890f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Map f14891g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Map f14892h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f14893i;
        private long j;
        private long k;

        public /* synthetic */ b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j, long j9, d dVar, com.applovin.impl.sdk.k kVar, Context context, a aVar) {
            this(map, map2, map3, cVar, maxAdFormat, j, j9, dVar, kVar, context);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            throw new IllegalStateException("Wrong callback invoked for ad: " + maxAd);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            this.f14887c.c(str);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.j;
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) maxError.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.f14885a.X().processWaterfallInfoPostback(str, this.f14889e, maxAdWaterfallInfoImpl, maxError, this.k, jElapsedRealtime);
            }
            boolean z3 = maxError.getCode() == -5603 && a7.c(this.f14885a) && ((Boolean) this.f14885a.a(l4.f14419W5)).booleanValue();
            if (this.f14885a.a(g3.f13949F7, this.f14889e) && this.f14888d.f14896c < this.f14893i && !z3) {
                c.e(this.f14888d);
                int iPow = (int) Math.pow(2.0d, this.f14888d.f14896c);
                AppLovinSdkUtils.runOnUiThreadDelayed(new m(this, iPow, str, 0), TimeUnit.SECONDS.toMillis(iPow));
                return;
            }
            this.f14888d.f14896c = 0;
            this.f14888d.f14895b.set(false);
            if (this.f14888d.f14897d != null) {
                MaxErrorImpl maxErrorImpl = (MaxErrorImpl) maxError;
                maxErrorImpl.setLoadTag(this.f14888d.f14894a);
                maxErrorImpl.setRequestLatencyMillis(jElapsedRealtime);
                l2.a(this.f14888d.f14897d, str, maxError);
                this.f14888d.f14897d = null;
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            q2 q2Var = (q2) maxAd;
            q2Var.i(this.f14888d.f14894a);
            q2Var.a(SystemClock.elapsedRealtime() - this.j);
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) q2Var.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.f14885a.X().processWaterfallInfoPostback(q2Var.getAdUnitId(), this.f14889e, maxAdWaterfallInfoImpl, null, this.k, q2Var.getRequestLatencyMillis());
            }
            this.f14887c.a(maxAd.getAdUnitId());
            this.f14888d.f14896c = 0;
            if (this.f14888d.f14897d == null) {
                this.f14887c.a(q2Var);
                this.f14888d.f14895b.set(false);
                return;
            }
            q2Var.A().c().a(this.f14888d.f14897d);
            this.f14888d.f14897d.onAdLoaded(q2Var);
            if (q2Var.M().endsWith("load")) {
                this.f14888d.f14897d.onAdRevenuePaid(q2Var);
            }
            this.f14888d.f14897d = null;
            if ((!this.f14885a.c(g3.f13945B7).contains(maxAd.getAdUnitId()) && !this.f14885a.a(g3.f13944A7, maxAd.getFormat())) || this.f14885a.s0().c() || this.f14885a.s0().d()) {
                this.f14888d.f14895b.set(false);
                return;
            }
            Context contextO = (Context) this.f14886b.get();
            if (contextO == null) {
                contextO = com.applovin.impl.sdk.k.o();
            }
            Context context = contextO;
            this.j = SystemClock.elapsedRealtime();
            this.k = System.currentTimeMillis();
            this.f14892h.put("art", EnumC1097h.SEQUENTIAL_OR_PRECACHE.b());
            this.f14887c.a(maxAd.getAdUnitId(), maxAd.getFormat(), this.f14890f, this.f14891g, this.f14892h, context, this);
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        private b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j, long j9, d dVar, com.applovin.impl.sdk.k kVar, Context context) {
            this.f14885a = kVar;
            this.f14886b = new WeakReference(context);
            this.f14887c = dVar;
            this.f14888d = cVar;
            this.f14889e = maxAdFormat;
            this.f14891g = map2;
            this.f14890f = map;
            this.f14892h = map3;
            this.j = j;
            this.k = j9;
            if (CollectionUtils.getBoolean(map2, "disable_auto_retries")) {
                this.f14893i = -1;
            } else if (maxAdFormat.isAdViewAd() && CollectionUtils.getBoolean(map2, "auto_refresh_stopped")) {
                this.f14893i = Math.min(2, ((Integer) kVar.a(g3.f13948E7)).intValue());
            } else {
                this.f14893i = ((Integer) kVar.a(g3.f13948E7)).intValue();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i7, String str) {
            this.f14891g.put("retry_delay_sec", Integer.valueOf(i7));
            this.f14891g.put("retry_attempt", Integer.valueOf(this.f14888d.f14896c));
            Context contextO = (Context) this.f14886b.get();
            if (contextO == null) {
                contextO = com.applovin.impl.sdk.k.o();
            }
            Context context = contextO;
            this.f14892h.put("art", EnumC1097h.EXPONENTIAL_RETRY.b());
            this.f14892h.put("era", Integer.valueOf(this.f14888d.f14896c));
            this.k = System.currentTimeMillis();
            this.f14887c.a(str, this.f14889e, this.f14890f, this.f14891g, this.f14892h, context, this);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f14895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14896c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile a.InterfaceC0025a f14897d;

        public /* synthetic */ c(String str, a aVar) {
            this(str);
        }

        public static /* synthetic */ int e(c cVar) {
            int i7 = cVar.f14896c;
            cVar.f14896c = i7 + 1;
            return i7;
        }

        private c(String str) {
            this.f14895b = new AtomicBoolean();
            this.f14894a = str;
        }
    }

    public d(com.applovin.impl.sdk.k kVar) {
        this.f14869a = kVar;
    }

    private String b(String str, String str2) {
        StringBuilder sbB = AbstractC4428f.b(str);
        sbB.append(str2 != null ? "-".concat(str2) : "");
        return sbB.toString();
    }

    private q2 e(String str) {
        q2 q2Var;
        synchronized (this.f14873e) {
            q2Var = (q2) this.f14872d.get(str);
            this.f14872d.remove(str);
        }
        return q2Var;
    }

    public void c(String str, String str2) {
        synchronized (this.f14871c) {
            this.f14870b.remove(b(str, str2));
        }
    }

    public boolean d(String str) {
        boolean z3;
        synchronized (this.f14873e) {
            z3 = this.f14872d.get(str) != null;
        }
        return z3;
    }

    public void a(String str, String str2, MaxAdFormat maxAdFormat, EnumC1097h enumC1097h, Map map, Map map2, Context context, a.InterfaceC0025a interfaceC0025a) {
        q2 q2VarE = (this.f14869a.s0().d() || a7.f(com.applovin.impl.sdk.k.o())) ? null : e(str);
        if (q2VarE != null) {
            q2VarE.i(str2);
            q2VarE.A().c().a(interfaceC0025a);
            interfaceC0025a.onAdLoaded(q2VarE);
            if (q2VarE.M().endsWith("load")) {
                interfaceC0025a.onAdRevenuePaid(q2VarE);
            }
        }
        c cVarA = a(str, str2);
        if (cVarA.f14895b.compareAndSet(false, true)) {
            if (q2VarE == null) {
                cVarA.f14897d = interfaceC0025a;
            }
            Map mapS = Z1.a.s();
            mapS.put("art", enumC1097h.b());
            if (StringUtils.isValidString(str2)) {
                mapS.put("alt", str2);
            }
            a(str, maxAdFormat, map, map2, mapS, context, new b(map, map2, mapS, cVarA, maxAdFormat, SystemClock.elapsedRealtime(), System.currentTimeMillis(), this, this.f14869a, context, null));
            return;
        }
        if (cVarA.f14897d != null && cVarA.f14897d != interfaceC0025a) {
            com.applovin.impl.sdk.o.j("MediationAdLoadManager", "Attempting to load ad for same ad unit id (" + str + ") while another ad load is already in progress!");
        }
        cVarA.f14897d = interfaceC0025a;
    }

    public int b(String str) {
        int iIntValue;
        synchronized (this.f14875g) {
            try {
                Integer num = (Integer) this.f14874f.get(str);
                iIntValue = num != null ? num.intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    public void c(String str) {
        synchronized (this.f14875g) {
            try {
                this.f14869a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14869a.O().a("MediationAdLoadManager", "Incrementing ad load failures count for ad unit ID: " + str);
                }
                Integer num = (Integer) this.f14874f.get(str);
                if (num == null) {
                    num = 0;
                }
                this.f14874f.put(str, Integer.valueOf(num.intValue() + 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, MaxAdFormat maxAdFormat, Map map, Map map2, Map map3, Context context, a.InterfaceC0025a interfaceC0025a) {
        this.f14869a.q0().a((w4) new d5(str, maxAdFormat, map, context, this.f14869a, new a(SystemClock.elapsedRealtime(), map3, str, maxAdFormat, map, map2, context, interfaceC0025a)), r5.b.MEDIATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(q2 q2Var) {
        synchronized (this.f14873e) {
            try {
                if (this.f14872d.containsKey(q2Var.getAdUnitId())) {
                    com.applovin.impl.sdk.o.h("AppLovinSdk", "Ad in cache already: " + q2Var.getAdUnitId());
                }
                this.f14872d.put(q2Var.getAdUnitId(), q2Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private c a(String str, String str2) {
        c cVar;
        synchronized (this.f14871c) {
            try {
                String strB = b(str, str2);
                cVar = (c) this.f14870b.get(strB);
                if (cVar == null) {
                    cVar = new c(str2, null);
                    this.f14870b.put(strB, cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        synchronized (this.f14875g) {
            try {
                this.f14869a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14869a.O().a("MediationAdLoadManager", "Clearing ad load failures count for ad unit ID: " + str);
                }
                this.f14874f.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
