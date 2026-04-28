package y0;

import h6.l0;

/* JADX INFO: loaded from: classes.dex */
public class e0 implements InterfaceC4644f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f39084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39085e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f39086f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f39087g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f39088h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f39089i;
    public final int j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l0 f39090l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l0 f39091m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f39092n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f39093o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f39094p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final l0 f39095q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final l0 f39096r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f39097s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f39098t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f39099u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f39100v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final c0 f39101w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final h6.W f39102x;

    static {
        new e0(new d0());
    }

    public e0(d0 d0Var) {
        this.f39081a = d0Var.f39063a;
        this.f39082b = d0Var.f39064b;
        this.f39083c = d0Var.f39065c;
        this.f39084d = d0Var.f39066d;
        this.f39089i = d0Var.f39067e;
        this.j = d0Var.f39068f;
        this.k = d0Var.f39069g;
        this.f39090l = d0Var.f39070h;
        this.f39091m = d0Var.f39071i;
        this.f39092n = d0Var.j;
        this.f39093o = d0Var.k;
        this.f39094p = d0Var.f39072l;
        this.f39095q = d0Var.f39073m;
        this.f39096r = d0Var.f39074n;
        this.f39097s = d0Var.f39075o;
        this.f39098t = d0Var.f39076p;
        this.f39099u = d0Var.f39077q;
        this.f39100v = d0Var.f39078r;
        this.f39101w = d0Var.f39079s;
        this.f39102x = d0Var.f39080t;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f39081a == e0Var.f39081a && this.f39082b == e0Var.f39082b && this.f39083c == e0Var.f39083c && this.f39084d == e0Var.f39084d && this.f39085e == e0Var.f39085e && this.f39086f == e0Var.f39086f && this.f39087g == e0Var.f39087g && this.f39088h == e0Var.f39088h && this.k == e0Var.k && this.f39089i == e0Var.f39089i && this.j == e0Var.j && this.f39090l.equals(e0Var.f39090l) && this.f39091m.equals(e0Var.f39091m) && this.f39092n == e0Var.f39092n && this.f39093o == e0Var.f39093o && this.f39094p == e0Var.f39094p && this.f39095q.equals(e0Var.f39095q) && this.f39096r.equals(e0Var.f39096r) && this.f39097s == e0Var.f39097s && this.f39098t == e0Var.f39098t && this.f39099u == e0Var.f39099u && this.f39100v == e0Var.f39100v && this.f39101w.equals(e0Var.f39101w) && this.f39102x.equals(e0Var.f39102x);
    }

    public int hashCode() {
        return this.f39102x.hashCode() + ((this.f39101w.f39062a.hashCode() + ((((((((((this.f39096r.hashCode() + ((this.f39095q.hashCode() + ((((((((this.f39091m.hashCode() + ((this.f39090l.hashCode() + ((((((((((((((((((((((this.f39081a + 31) * 31) + this.f39082b) * 31) + this.f39083c) * 31) + this.f39084d) * 31) + this.f39085e) * 31) + this.f39086f) * 31) + this.f39087g) * 31) + this.f39088h) * 31) + (this.k ? 1 : 0)) * 31) + this.f39089i) * 31) + this.j) * 31)) * 31)) * 31) + this.f39092n) * 31) + this.f39093o) * 31) + this.f39094p) * 31)) * 31)) * 31) + this.f39097s) * 31) + (this.f39098t ? 1 : 0)) * 31) + (this.f39099u ? 1 : 0)) * 31) + (this.f39100v ? 1 : 0)) * 31)) * 31);
    }
}
