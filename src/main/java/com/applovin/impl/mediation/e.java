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
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f14933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f14934b = new HashMap(4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f14935c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f14936d = new HashMap(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f14937e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f14938f = Collections.synchronizedMap(new HashMap(4));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f14939g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f14940h = new Object();

    public class a implements d5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f14941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f14942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f14943c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ MaxAdFormat f14944d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Map f14945e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Map f14946f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Context f14947g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ a.InterfaceC0025a f14948h;

        public a(long j, Map map, String str, MaxAdFormat maxAdFormat, Map map2, Map map3, Context context, a.InterfaceC0025a interfaceC0025a) {
            this.f14941a = j;
            this.f14942b = map;
            this.f14943c = str;
            this.f14944d = maxAdFormat;
            this.f14945e = map2;
            this.f14946f = map3;
            this.f14947g = context;
            this.f14948h = interfaceC0025a;
        }

        @Override // com.applovin.impl.d5.b
        public void a(JSONArray jSONArray) {
            this.f14942b.put("sct_ms", Long.valueOf(SystemClock.elapsedRealtime() - this.f14941a));
            this.f14942b.put("calfc", Integer.valueOf(e.this.b(this.f14943c)));
            j5 j5Var = new j5(this.f14943c, this.f14944d, this.f14945e, this.f14946f, this.f14942b, jSONArray, this.f14947g, e.this.f14933a, this.f14948h);
            if (((Boolean) e.this.f14933a.a(g3.f13957L7)).booleanValue()) {
                e.this.f14933a.q0().a((w4) j5Var, r5.b.MEDIATION);
            } else {
                e.this.f14933a.q0().a(j5Var);
            }
        }
    }

    public static class b implements a.InterfaceC0025a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.applovin.impl.sdk.k f14950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakReference f14951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e f14952c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f14953d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final MaxAdFormat f14954e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Map f14955f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Map f14956g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Map f14957h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f14958i;
        private long j;
        private long k;

        public /* synthetic */ b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j, long j9, e eVar, com.applovin.impl.sdk.k kVar, Context context, a aVar) {
            this(map, map2, map3, cVar, maxAdFormat, j, j9, eVar, kVar, context);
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
            this.f14952c.d(str);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.j;
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) maxError.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.f14950a.X().processWaterfallInfoPostback(str, this.f14954e, maxAdWaterfallInfoImpl, maxError, this.k, jElapsedRealtime);
            }
            boolean z3 = maxError.getCode() == -5603 && a7.c(this.f14950a) && ((Boolean) this.f14950a.a(l4.f14419W5)).booleanValue();
            if (this.f14950a.a(g3.f13949F7, this.f14954e) && this.f14953d.f14961c < this.f14958i && !z3) {
                c.e(this.f14953d);
                int iPow = (int) Math.pow(2.0d, this.f14953d.f14961c);
                AppLovinSdkUtils.runOnUiThreadDelayed(new m(this, iPow, str, 1), TimeUnit.SECONDS.toMillis(iPow));
                return;
            }
            this.f14953d.f14961c = 0;
            this.f14953d.f14960b.set(false);
            if (this.f14953d.f14962d != null) {
                MaxErrorImpl maxErrorImpl = (MaxErrorImpl) maxError;
                maxErrorImpl.setLoadTag(this.f14953d.f14959a);
                maxErrorImpl.setRequestLatencyMillis(jElapsedRealtime);
                l2.a(this.f14953d.f14962d, str, maxError);
                this.f14953d.f14962d = null;
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            int sizeSafely;
            q2 q2Var = (q2) maxAd;
            q2Var.i(this.f14953d.f14959a);
            q2Var.a(SystemClock.elapsedRealtime() - this.j);
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) q2Var.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.f14950a.X().processWaterfallInfoPostback(q2Var.getAdUnitId(), this.f14954e, maxAdWaterfallInfoImpl, null, this.k, q2Var.getRequestLatencyMillis());
            }
            this.f14952c.a(maxAd.getAdUnitId());
            this.f14953d.f14961c = 0;
            if (this.f14953d.f14962d == null) {
                this.f14952c.a(q2Var);
                this.f14953d.f14960b.set(false);
                int iK = q2Var.K();
                synchronized (this.f14952c.f14937e) {
                    sizeSafely = CollectionUtils.getSizeSafely((Queue) this.f14952c.f14936d.get(maxAd.getAdUnitId()));
                }
                if (sizeSafely < iK) {
                    int i7 = sizeSafely + 1;
                    this.f14950a.O();
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f14950a.O().a("MediationAdLoadManagerV2", Z1.a.e(i7, iK, "Preloading waterfall ", " of "));
                    }
                    a(maxAd);
                    return;
                }
                return;
            }
            q2Var.A().c().a(this.f14953d.f14962d);
            this.f14953d.f14962d.onAdLoaded(q2Var);
            this.f14952c.f14938f.put(maxAd.getAdUnitId(), q2Var);
            if (q2Var.M().endsWith("load")) {
                this.f14953d.f14962d.onAdRevenuePaid(q2Var);
            }
            this.f14953d.f14962d = null;
            if ((!this.f14950a.c(g3.f13945B7).contains(maxAd.getAdUnitId()) && !this.f14950a.a(g3.f13944A7, maxAd.getFormat())) || this.f14950a.s0().c() || this.f14950a.s0().d()) {
                this.f14953d.f14960b.set(false);
                return;
            }
            int iK2 = q2Var.K();
            this.f14950a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f14950a.O().a("MediationAdLoadManagerV2", "Preloading waterfall 1 of " + iK2);
            }
            a(maxAd);
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        private b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j, long j9, e eVar, com.applovin.impl.sdk.k kVar, Context context) {
            this.f14950a = kVar;
            this.f14951b = new WeakReference(context);
            this.f14952c = eVar;
            this.f14953d = cVar;
            this.f14954e = maxAdFormat;
            this.f14956g = map2;
            this.f14955f = map;
            this.f14957h = map3;
            this.j = j;
            this.k = j9;
            if (CollectionUtils.getBoolean(map2, "disable_auto_retries")) {
                this.f14958i = -1;
            } else if (maxAdFormat.isAdViewAd() && CollectionUtils.getBoolean(map2, "auto_refresh_stopped")) {
                this.f14958i = Math.min(2, ((Integer) kVar.a(g3.f13948E7)).intValue());
            } else {
                this.f14958i = ((Integer) kVar.a(g3.f13948E7)).intValue();
            }
        }

        private void a(MaxAd maxAd) {
            Context contextO = (Context) this.f14951b.get();
            if (contextO == null) {
                contextO = com.applovin.impl.sdk.k.o();
            }
            Context context = contextO;
            this.j = SystemClock.elapsedRealtime();
            this.k = System.currentTimeMillis();
            this.f14957h.put("art", EnumC1097h.SEQUENTIAL_OR_PRECACHE.b());
            this.f14952c.a(maxAd.getAdUnitId(), maxAd.getFormat(), this.f14955f, this.f14956g, this.f14957h, context, this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i7, String str) {
            this.f14956g.put("retry_delay_sec", Integer.valueOf(i7));
            this.f14956g.put("retry_attempt", Integer.valueOf(this.f14953d.f14961c));
            Context contextO = (Context) this.f14951b.get();
            if (contextO == null) {
                contextO = com.applovin.impl.sdk.k.o();
            }
            Context context = contextO;
            this.f14957h.put("art", EnumC1097h.EXPONENTIAL_RETRY.b());
            this.f14957h.put("era", Integer.valueOf(this.f14953d.f14961c));
            this.k = System.currentTimeMillis();
            this.f14952c.a(str, this.f14954e, this.f14955f, this.f14956g, this.f14957h, context, this);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f14960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14961c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile a.InterfaceC0025a f14962d;

        public /* synthetic */ c(String str, a aVar) {
            this(str);
        }

        public static /* synthetic */ int e(c cVar) {
            int i7 = cVar.f14961c;
            cVar.f14961c = i7 + 1;
            return i7;
        }

        private c(String str) {
            this.f14960b = new AtomicBoolean();
            this.f14959a = str;
        }
    }

    public e(com.applovin.impl.sdk.k kVar) {
        this.f14933a = kVar;
    }

    private String b(String str, String str2) {
        StringBuilder sbB = AbstractC4428f.b(str);
        sbB.append(str2 != null ? "-".concat(str2) : "");
        return sbB.toString();
    }

    private q2 f(String str) {
        synchronized (this.f14937e) {
            try {
                Queue queue = (Queue) this.f14936d.get(str);
                if (CollectionUtils.isEmpty(queue)) {
                    return null;
                }
                return (q2) queue.poll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e(String str) {
        boolean z3;
        synchronized (this.f14937e) {
            z3 = !CollectionUtils.isEmpty((Queue) this.f14936d.get(str));
        }
        return z3;
    }

    public Queue c(String str) {
        ArrayDeque arrayDeque = new ArrayDeque();
        q2 q2Var = (q2) this.f14938f.get(str);
        if (q2Var != null) {
            arrayDeque.add(q2Var);
        }
        synchronized (this.f14935c) {
            try {
                Queue queue = (Queue) this.f14936d.get(str);
                if (queue != null) {
                    arrayDeque.addAll(queue);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayDeque;
    }

    public void d(String str) {
        synchronized (this.f14940h) {
            try {
                this.f14933a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14933a.O().a("MediationAdLoadManagerV2", "Incrementing ad load failures count for ad unit ID: " + str);
                }
                Integer num = (Integer) this.f14939g.get(str);
                if (num == null) {
                    num = 0;
                }
                this.f14939g.put(str, Integer.valueOf(num.intValue() + 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str, String str2, MaxAdFormat maxAdFormat, EnumC1097h enumC1097h, Map map, Map map2, Context context, a.InterfaceC0025a interfaceC0025a) {
        q2 q2VarF = (this.f14933a.s0().d() || a7.f(com.applovin.impl.sdk.k.o())) ? null : f(str);
        if (q2VarF != null) {
            q2VarF.i(str2);
            q2VarF.A().c().a(interfaceC0025a);
            interfaceC0025a.onAdLoaded(q2VarF);
            this.f14938f.put(str, q2VarF);
            if (q2VarF.M().endsWith("load")) {
                interfaceC0025a.onAdRevenuePaid(q2VarF);
            }
        }
        c cVarA = a(str, str2);
        if (cVarA.f14960b.compareAndSet(false, true)) {
            if (q2VarF == null) {
                cVarA.f14962d = interfaceC0025a;
            }
            Map mapS = Z1.a.s();
            mapS.put("art", enumC1097h.b());
            if (StringUtils.isValidString(str2)) {
                mapS.put("alt", str2);
            }
            a(str, maxAdFormat, map, map2, mapS, context, new b(map, map2, mapS, cVarA, maxAdFormat, SystemClock.elapsedRealtime(), System.currentTimeMillis(), this, this.f14933a, context, null));
            return;
        }
        if (cVarA.f14962d != null && cVarA.f14962d != interfaceC0025a) {
            com.applovin.impl.sdk.o.j("MediationAdLoadManagerV2", "Attempting to load ad for same ad unit id (" + str + ") while another ad load is already in progress!");
        }
        cVarA.f14962d = interfaceC0025a;
    }

    public int b(String str) {
        int iIntValue;
        synchronized (this.f14940h) {
            try {
                Integer num = (Integer) this.f14939g.get(str);
                iIntValue = num != null ? num.intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    public void c(String str, String str2) {
        synchronized (this.f14935c) {
            this.f14934b.remove(b(str, str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, MaxAdFormat maxAdFormat, Map map, Map map2, Map map3, Context context, a.InterfaceC0025a interfaceC0025a) {
        this.f14933a.q0().a((w4) new d5(str, maxAdFormat, map, context, this.f14933a, new a(SystemClock.elapsedRealtime(), map3, str, maxAdFormat, map, map2, context, interfaceC0025a)), r5.b.MEDIATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(q2 q2Var) {
        synchronized (this.f14937e) {
            try {
                Queue arrayDeque = (Queue) this.f14936d.get(q2Var.getAdUnitId());
                if (arrayDeque == null) {
                    arrayDeque = new ArrayDeque();
                    this.f14936d.put(q2Var.getAdUnitId(), arrayDeque);
                }
                arrayDeque.add(q2Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private c a(String str, String str2) {
        c cVar;
        synchronized (this.f14935c) {
            try {
                String strB = b(str, str2);
                cVar = (c) this.f14934b.get(strB);
                if (cVar == null) {
                    cVar = new c(str2, null);
                    this.f14934b.put(strB, cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        synchronized (this.f14940h) {
            try {
                this.f14933a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14933a.O().a("MediationAdLoadManagerV2", "Clearing ad load failures count for ad unit ID: " + str);
                }
                this.f14939g.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
