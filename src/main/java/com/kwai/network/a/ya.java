package com.kwai.network.a;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.kwai.network.a.ub;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class ya {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f23751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ac f23756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Executor f23757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f23758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f23759i;
    public final boolean j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f23760l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f23761m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final kb f23762n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ra f23763o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ka f23764p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ub f23765q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final qb f23766r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final wa f23767s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ub f23768t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ub f23769u;

    public static class a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final kb f23770A = kb.FIFO;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f23771a;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public String f23790v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public qb f23792x;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23772b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f23773c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f23774d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f23775e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ac f23776f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Executor f23777g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Executor f23778h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Executor f23779i = null;
        public boolean j = false;
        public boolean k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f23780l = 3;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f23781m = 3;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f23782n = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public kb f23783o = f23770A;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f23784p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public long f23785q = 0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f23786r = 0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public ra f23787s = null;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public ka f23788t = null;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public oa f23789u = null;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public ub f23791w = null;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public wa f23793y = null;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public boolean f23794z = false;

        public a(Context context) {
            this.f23771a = context.getApplicationContext();
        }
    }

    public static class b implements ub {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ub f23795a;

        public b(ub ubVar) {
            this.f23795a = ubVar;
        }

        @Override // com.kwai.network.a.ub
        public InputStream a(String str, Object obj) {
            int iOrdinal = ub.a.c(str).ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                throw new IllegalStateException();
            }
            return this.f23795a.a(str, obj);
        }
    }

    public static class c implements ub {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ub f23796a;

        public c(ub ubVar) {
            this.f23796a = ubVar;
        }

        @Override // com.kwai.network.a.ub
        public InputStream a(String str, Object obj) {
            InputStream inputStreamA = this.f23796a.a(str, obj);
            int iOrdinal = ub.a.c(str).ordinal();
            return (iOrdinal == 0 || iOrdinal == 1) ? new gb(inputStreamA) : inputStreamA;
        }
    }

    public ya(a aVar) {
        this.f23751a = aVar.f23771a.getResources();
        this.f23752b = aVar.f23772b;
        this.f23753c = aVar.f23773c;
        this.f23754d = aVar.f23774d;
        this.f23755e = aVar.f23775e;
        this.f23756f = aVar.f23776f;
        this.f23757g = aVar.f23777g;
        this.f23758h = aVar.f23778h;
        this.f23759i = aVar.f23779i;
        this.f23760l = aVar.f23780l;
        this.f23761m = aVar.f23781m;
        this.f23762n = aVar.f23783o;
        this.f23764p = aVar.f23788t;
        this.f23763o = aVar.f23787s;
        this.f23767s = aVar.f23793y;
        ub ubVar = aVar.f23791w;
        this.f23765q = ubVar;
        this.f23766r = aVar.f23792x;
        this.j = aVar.j;
        this.k = aVar.k;
        this.f23768t = new b(ubVar);
        this.f23769u = new c(ubVar);
        cc.a(aVar.f23794z);
    }

    public ib a() {
        DisplayMetrics displayMetrics = this.f23751a.getDisplayMetrics();
        int i7 = this.f23752b;
        if (i7 <= 0) {
            i7 = displayMetrics.widthPixels;
        }
        int i9 = this.f23753c;
        if (i9 <= 0) {
            i9 = displayMetrics.heightPixels;
        }
        return new ib(i7, i9);
    }
}
