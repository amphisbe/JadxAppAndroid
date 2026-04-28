package T2;

import B2.h;
import B2.l;
import D2.m;
import K2.AbstractC0513d;
import K2.n;
import K2.s;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7438a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f7441d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7446i;
    public Drawable j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7449n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7450o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7452q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f7439b = m.f1334d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.bumptech.glide.g f7440c = com.bumptech.glide.g.f16585c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7442e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7443f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7444g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public B2.e f7445h = W2.a.f8085b;
    public h k = new h();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public X2.c f7447l = new X2.c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Class f7448m = Object.class;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7451p = true;

    public static boolean f(int i7, int i9) {
        return (i7 & i9) != 0;
    }

    public a a(a aVar) {
        if (this.f7450o) {
            return clone().a(aVar);
        }
        int i7 = aVar.f7438a;
        if (f(aVar.f7438a, 1048576)) {
            this.f7452q = aVar.f7452q;
        }
        if (f(aVar.f7438a, 4)) {
            this.f7439b = aVar.f7439b;
        }
        if (f(aVar.f7438a, 8)) {
            this.f7440c = aVar.f7440c;
        }
        if (f(aVar.f7438a, 16)) {
            this.f7438a &= -33;
        }
        if (f(aVar.f7438a, 32)) {
            this.f7438a &= -17;
        }
        if (f(aVar.f7438a, 64)) {
            this.f7441d = aVar.f7441d;
            this.f7438a &= -129;
        }
        if (f(aVar.f7438a, 128)) {
            this.f7441d = null;
            this.f7438a &= -65;
        }
        if (f(aVar.f7438a, 256)) {
            this.f7442e = aVar.f7442e;
        }
        if (f(aVar.f7438a, 512)) {
            this.f7444g = aVar.f7444g;
            this.f7443f = aVar.f7443f;
        }
        if (f(aVar.f7438a, 1024)) {
            this.f7445h = aVar.f7445h;
        }
        if (f(aVar.f7438a, 4096)) {
            this.f7448m = aVar.f7448m;
        }
        if (f(aVar.f7438a, 8192)) {
            this.j = aVar.j;
            this.f7438a &= -16385;
        }
        if (f(aVar.f7438a, 16384)) {
            this.j = null;
            this.f7438a &= -8193;
        }
        if (f(aVar.f7438a, 131072)) {
            this.f7446i = aVar.f7446i;
        }
        if (f(aVar.f7438a, 2048)) {
            this.f7447l.putAll(aVar.f7447l);
            this.f7451p = aVar.f7451p;
        }
        this.f7438a |= aVar.f7438a;
        this.k.f477b.j(aVar.k.f477b);
        k();
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            h hVar = new h();
            aVar.k = hVar;
            hVar.f477b.j(this.k.f477b);
            X2.c cVar = new X2.c();
            aVar.f7447l = cVar;
            cVar.putAll(this.f7447l);
            aVar.f7449n = false;
            aVar.f7450o = false;
            return aVar;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    public final a c(Class cls) {
        if (this.f7450o) {
            return clone().c(cls);
        }
        this.f7448m = cls;
        this.f7438a |= 4096;
        k();
        return this;
    }

    public final a d(m mVar) {
        if (this.f7450o) {
            return clone().d(mVar);
        }
        this.f7439b = mVar;
        this.f7438a |= 4;
        k();
        return this;
    }

    public final a e(Drawable drawable) {
        if (this.f7450o) {
            return clone().e(drawable);
        }
        this.j = drawable;
        this.f7438a = (this.f7438a | 8192) & (-16385);
        k();
        return this;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        aVar.getClass();
        return Float.compare(1.0f, 1.0f) == 0 && X2.m.a(null, null) && X2.m.a(this.f7441d, aVar.f7441d) && X2.m.a(this.j, aVar.j) && this.f7442e == aVar.f7442e && this.f7443f == aVar.f7443f && this.f7444g == aVar.f7444g && this.f7446i == aVar.f7446i && this.f7439b.equals(aVar.f7439b) && this.f7440c == aVar.f7440c && this.k.equals(aVar.k) && this.f7447l.equals(aVar.f7447l) && this.f7448m.equals(aVar.f7448m) && this.f7445h.equals(aVar.f7445h) && X2.m.a(null, null);
    }

    public final a g(n nVar, AbstractC0513d abstractC0513d) {
        if (this.f7450o) {
            return clone().g(nVar, abstractC0513d);
        }
        l(n.f4650g, nVar);
        return o(abstractC0513d, false);
    }

    public final a h(int i7, int i9) {
        if (this.f7450o) {
            return clone().h(i7, i9);
        }
        this.f7444g = i7;
        this.f7443f = i9;
        this.f7438a |= 512;
        k();
        return this;
    }

    public final int hashCode() {
        char[] cArr = X2.m.f8308a;
        return X2.m.g(X2.m.g(X2.m.g(X2.m.g(X2.m.g(X2.m.g(X2.m.g(X2.m.f(0, X2.m.f(0, X2.m.f(1, X2.m.f(this.f7446i ? 1 : 0, X2.m.f(this.f7444g, X2.m.f(this.f7443f, X2.m.f(this.f7442e ? 1 : 0, X2.m.g(X2.m.f(0, X2.m.g(X2.m.f(0, X2.m.g(X2.m.f(0, X2.m.f(Float.floatToIntBits(1.0f), 17)), null)), this.f7441d)), this.j)))))))), this.f7439b), this.f7440c), this.k), this.f7447l), this.f7448m), this.f7445h), null);
    }

    public final a i(Drawable drawable) {
        if (this.f7450o) {
            return clone().i(drawable);
        }
        this.f7441d = drawable;
        this.f7438a = (this.f7438a | 64) & (-129);
        k();
        return this;
    }

    public final a j() {
        com.bumptech.glide.g gVar = com.bumptech.glide.g.f16586d;
        if (this.f7450o) {
            return clone().j();
        }
        this.f7440c = gVar;
        this.f7438a |= 8;
        k();
        return this;
    }

    public final void k() {
        if (this.f7449n) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    public final a l(B2.g gVar, n nVar) {
        if (this.f7450o) {
            return clone().l(gVar, nVar);
        }
        X2.g.b(gVar);
        this.k.f477b.put(gVar, nVar);
        k();
        return this;
    }

    public final a m(W2.b bVar) {
        if (this.f7450o) {
            return clone().m(bVar);
        }
        this.f7445h = bVar;
        this.f7438a |= 1024;
        k();
        return this;
    }

    public final a n() {
        if (this.f7450o) {
            return clone().n();
        }
        this.f7442e = false;
        this.f7438a |= 256;
        k();
        return this;
    }

    public final a o(l lVar, boolean z3) {
        if (this.f7450o) {
            return clone().o(lVar, z3);
        }
        s sVar = new s(lVar, z3);
        p(Bitmap.class, lVar, z3);
        p(Drawable.class, sVar, z3);
        p(BitmapDrawable.class, sVar, z3);
        p(O2.b.class, new O2.c(lVar), z3);
        k();
        return this;
    }

    public final a p(Class cls, l lVar, boolean z3) {
        if (this.f7450o) {
            return clone().p(cls, lVar, z3);
        }
        X2.g.b(lVar);
        this.f7447l.put(cls, lVar);
        int i7 = this.f7438a;
        this.f7438a = 67584 | i7;
        this.f7451p = false;
        if (z3) {
            this.f7438a = i7 | 198656;
            this.f7446i = true;
        }
        k();
        return this;
    }

    public final a q() {
        if (this.f7450o) {
            return clone().q();
        }
        this.f7452q = true;
        this.f7438a |= 1048576;
        k();
        return this;
    }
}
