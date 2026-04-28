package com.mbridge.msdk.thrid.okhttp;

import java.util.concurrent.TimeUnit;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f28058n = new a().b().a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f28059o = new a().c().a(Integer.MAX_VALUE, TimeUnit.SECONDS).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f28060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f28061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f28062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f28063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f28064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f28065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f28066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f28067h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f28068i;
    private final boolean j;
    private final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f28069l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    String f28070m;

    private c(boolean z3, boolean z7, int i7, int i9, boolean z10, boolean z11, boolean z12, int i10, int i11, boolean z13, boolean z14, boolean z15, String str) {
        this.f28060a = z3;
        this.f28061b = z7;
        this.f28062c = i7;
        this.f28063d = i9;
        this.f28064e = z10;
        this.f28065f = z11;
        this.f28066g = z12;
        this.f28067h = i10;
        this.f28068i = i11;
        this.j = z13;
        this.k = z14;
        this.f28069l = z15;
        this.f28070m = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.mbridge.msdk.thrid.okhttp.c a(com.mbridge.msdk.thrid.okhttp.p r22) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.c.a(com.mbridge.msdk.thrid.okhttp.p):com.mbridge.msdk.thrid.okhttp.c");
    }

    public boolean b() {
        return this.f28064e;
    }

    public boolean c() {
        return this.f28065f;
    }

    public int d() {
        return this.f28062c;
    }

    public int e() {
        return this.f28067h;
    }

    public int f() {
        return this.f28068i;
    }

    public boolean g() {
        return this.f28066g;
    }

    public boolean h() {
        return this.f28060a;
    }

    public boolean i() {
        return this.f28061b;
    }

    public boolean j() {
        return this.j;
    }

    public String toString() {
        String str = this.f28070m;
        if (str != null) {
            return str;
        }
        String strA = a();
        this.f28070m = strA;
        return strA;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f28071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f28072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f28073c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f28074d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f28075e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f28076f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f28077g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f28078h;

        public a a(int i7, TimeUnit timeUnit) {
            if (i7 < 0) {
                throw new IllegalArgumentException(AbstractC3879d.k(i7, "maxStale < 0: "));
            }
            long seconds = timeUnit.toSeconds(i7);
            this.f28074d = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
            return this;
        }

        public a b() {
            this.f28071a = true;
            return this;
        }

        public a c() {
            this.f28076f = true;
            return this;
        }

        public c a() {
            return new c(this);
        }
    }

    public c(a aVar) {
        this.f28060a = aVar.f28071a;
        this.f28061b = aVar.f28072b;
        this.f28062c = aVar.f28073c;
        this.f28063d = -1;
        this.f28064e = false;
        this.f28065f = false;
        this.f28066g = false;
        this.f28067h = aVar.f28074d;
        this.f28068i = aVar.f28075e;
        this.j = aVar.f28076f;
        this.k = aVar.f28077g;
        this.f28069l = aVar.f28078h;
    }

    private String a() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f28060a) {
            sb2.append("no-cache, ");
        }
        if (this.f28061b) {
            sb2.append("no-store, ");
        }
        if (this.f28062c != -1) {
            sb2.append("max-age=");
            sb2.append(this.f28062c);
            sb2.append(", ");
        }
        if (this.f28063d != -1) {
            sb2.append("s-maxage=");
            sb2.append(this.f28063d);
            sb2.append(", ");
        }
        if (this.f28064e) {
            sb2.append("private, ");
        }
        if (this.f28065f) {
            sb2.append("public, ");
        }
        if (this.f28066g) {
            sb2.append("must-revalidate, ");
        }
        if (this.f28067h != -1) {
            sb2.append("max-stale=");
            sb2.append(this.f28067h);
            sb2.append(", ");
        }
        if (this.f28068i != -1) {
            sb2.append("min-fresh=");
            sb2.append(this.f28068i);
            sb2.append(", ");
        }
        if (this.j) {
            sb2.append("only-if-cached, ");
        }
        if (this.k) {
            sb2.append("no-transform, ");
        }
        if (this.f28069l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        return sb2.toString();
    }
}
