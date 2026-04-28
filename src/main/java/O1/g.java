package o1;

import android.text.Layout;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f35343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35347e;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f35352l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Layout.Alignment f35355o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Layout.Alignment f35356p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f35358r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35348f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35349g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35350h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f35351i = -1;
    public int j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f35353m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f35354n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f35357q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f35359s = Float.MAX_VALUE;

    public final void a(g gVar) {
        int i7;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f35345c && gVar.f35345c) {
                this.f35344b = gVar.f35344b;
                this.f35345c = true;
            }
            if (this.f35350h == -1) {
                this.f35350h = gVar.f35350h;
            }
            if (this.f35351i == -1) {
                this.f35351i = gVar.f35351i;
            }
            if (this.f35343a == null && (str = gVar.f35343a) != null) {
                this.f35343a = str;
            }
            if (this.f35348f == -1) {
                this.f35348f = gVar.f35348f;
            }
            if (this.f35349g == -1) {
                this.f35349g = gVar.f35349g;
            }
            if (this.f35354n == -1) {
                this.f35354n = gVar.f35354n;
            }
            if (this.f35355o == null && (alignment2 = gVar.f35355o) != null) {
                this.f35355o = alignment2;
            }
            if (this.f35356p == null && (alignment = gVar.f35356p) != null) {
                this.f35356p = alignment;
            }
            if (this.f35357q == -1) {
                this.f35357q = gVar.f35357q;
            }
            if (this.j == -1) {
                this.j = gVar.j;
                this.k = gVar.k;
            }
            if (this.f35358r == null) {
                this.f35358r = gVar.f35358r;
            }
            if (this.f35359s == Float.MAX_VALUE) {
                this.f35359s = gVar.f35359s;
            }
            if (!this.f35347e && gVar.f35347e) {
                this.f35346d = gVar.f35346d;
                this.f35347e = true;
            }
            if (this.f35353m != -1 || (i7 = gVar.f35353m) == -1) {
                return;
            }
            this.f35353m = i7;
        }
    }
}
