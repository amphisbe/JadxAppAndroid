package com.applovin.impl;

import android.os.SystemClock;
import com.applovin.mediation.MaxAdFormat;
import java.util.HashMap;
import java.util.Map;
import m.AbstractC3879d;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public class p4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f15194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f15195b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f15196c = new Object();

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15197a;

        static {
            int[] iArr = new int[b.values().length];
            f15197a = iArr;
            try {
                iArr[b.AD_FORMAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15197a[b.AD_UNIT_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15197a[b.ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum b {
        AD_FORMAT,
        AD_UNIT_ID,
        ALL
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q4 f15202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f15203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f15204c;

        public /* synthetic */ c(q4 q4Var, long j, a aVar) {
            this(q4Var, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean d() {
            return SystemClock.elapsedRealtime() - this.f15204c > this.f15203b;
        }

        public boolean a(Object obj) {
            return obj instanceof c;
        }

        public q4 c() {
            return this.f15202a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (!cVar.a((Object) this) || b() != cVar.b() || a() != cVar.a()) {
                return false;
            }
            q4 q4VarC = c();
            q4 q4VarC2 = cVar.c();
            return q4VarC != null ? q4VarC.equals(q4VarC2) : q4VarC2 == null;
        }

        public int hashCode() {
            long jB = b();
            long jA = a();
            q4 q4VarC = c();
            return ((((((int) (jB ^ (jB >>> 32))) + 59) * 59) + ((int) ((jA >>> 32) ^ jA))) * 59) + (q4VarC == null ? 43 : q4VarC.hashCode());
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("SignalCacheManager.SignalWrapper(signal=");
            sb2.append(c());
            sb2.append(", expirationTimeMillis=");
            sb2.append(b());
            sb2.append(", cacheTimestampMillis=");
            return Z1.a.g(a(), ")", sb2);
        }

        private c(q4 q4Var, long j) {
            this.f15202a = q4Var;
            this.f15203b = j;
            this.f15204c = SystemClock.elapsedRealtime();
        }

        public long b() {
            return this.f15203b;
        }

        public long a() {
            return this.f15204c;
        }
    }

    public p4(com.applovin.impl.sdk.k kVar) {
        this.f15194a = kVar;
    }

    public void a(q4 q4Var, r4 r4Var, String str, MaxAdFormat maxAdFormat) {
        if (q4Var == null) {
            return;
        }
        long jU = r4Var.u();
        if (jU <= 0) {
            return;
        }
        this.f15194a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f15194a.O().a("SignalCacheManager", "Caching signal for: " + r4Var);
        }
        String strA = a(r4Var, str, maxAdFormat);
        c cVar = new c(q4Var, jU, null);
        synchronized (this.f15196c) {
            this.f15195b.put(strA, cVar);
        }
    }

    public q4 b(r4 r4Var, String str, MaxAdFormat maxAdFormat) {
        String strA = a(r4Var, str, maxAdFormat);
        synchronized (this.f15196c) {
            try {
                c cVar = (c) this.f15195b.get(strA);
                if (cVar == null) {
                    return null;
                }
                if (cVar.d()) {
                    this.f15195b.remove(strA);
                    return null;
                }
                this.f15194a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f15194a.O().a("SignalCacheManager", "Returning cached signal for: " + r4Var);
                }
                return cVar.f15202a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private String a(r4 r4Var, String str, MaxAdFormat maxAdFormat) {
        String strC = r4Var.c();
        int i7 = a.f15197a[r4Var.t().ordinal()];
        if (i7 != 1) {
            return i7 != 2 ? strC : AbstractC3879d.n(strC, "_", str);
        }
        StringBuilder sbC = AbstractC4428f.c(strC, "_");
        sbC.append(maxAdFormat.getLabel());
        return sbC.toString();
    }
}
