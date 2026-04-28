package Gb;

import D2.F;
import Fb.AbstractC0478b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends Yb.l implements Fb.o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f3469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0478b f3470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A f3471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Fb.o[] f3472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Z5.e f3473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Fb.h f3474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3475i;

    public w(F composer, AbstractC0478b json, A mode, Fb.o[] oVarArr) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.f3469c = composer;
        this.f3470d = json;
        this.f3471e = mode;
        this.f3472f = oVarArr;
        this.f3473g = json.f3082b;
        this.f3474h = json.f3081a;
        int iOrdinal = mode.ordinal();
        if (oVarArr != null) {
            Fb.o oVar = oVarArr[iOrdinal];
            if (oVar == null && oVar == this) {
                return;
            }
            oVarArr[iOrdinal] = this;
        }
    }

    @Override // Yb.l, Db.d
    public final void B(char c5) {
        F(String.valueOf(c5));
    }

    @Override // Yb.l, Db.d
    public final void D(int i7) {
        if (this.f3475i) {
            F(String.valueOf(i7));
        } else {
            this.f3469c.l(i7);
        }
    }

    @Override // Fb.o
    public final void E(Fb.j element) {
        Intrinsics.checkNotNullParameter(element, "element");
        v(Fb.m.f3119a, element);
    }

    @Override // Yb.l, Db.d
    public final void F(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f3469c.p(value);
    }

    @Override // Yb.l
    public final void P(Cb.g descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int iOrdinal = this.f3471e.ordinal();
        boolean z3 = true;
        F f5 = this.f3469c;
        if (iOrdinal == 1) {
            if (!f5.f1254b) {
                f5.k(',');
            }
            f5.i();
            return;
        }
        if (iOrdinal == 2) {
            if (f5.f1254b) {
                this.f3475i = true;
                f5.i();
                return;
            }
            if (i7 % 2 == 0) {
                f5.k(',');
                f5.i();
            } else {
                f5.k(':');
                f5.r();
                z3 = false;
            }
            this.f3475i = z3;
            return;
        }
        if (iOrdinal != 3) {
            if (!f5.f1254b) {
                f5.k(',');
            }
            f5.i();
            F(descriptor.e(i7));
            f5.k(':');
            f5.r();
            return;
        }
        if (i7 == 0) {
            this.f3475i = true;
        }
        if (i7 == 1) {
            f5.k(',');
            f5.r();
            this.f3475i = false;
        }
    }

    @Override // Db.d
    public final Z5.e a() {
        return this.f3473g;
    }

    @Override // Yb.l, Db.d
    public final Db.b b(Cb.g descriptor) {
        Fb.o oVar;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        AbstractC0478b abstractC0478b = this.f3470d;
        A aN = l.n(descriptor, abstractC0478b);
        char c5 = aN.f3407a;
        F f5 = this.f3469c;
        f5.k(c5);
        f5.f();
        if (this.f3471e == aN) {
            return this;
        }
        Fb.o[] oVarArr = this.f3472f;
        return (oVarArr == null || (oVar = oVarArr[aN.ordinal()]) == null) ? new w(f5, abstractC0478b, aN, oVarArr) : oVar;
    }

    @Override // Yb.l, Db.b
    public final void c(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        A a3 = this.f3471e;
        F f5 = this.f3469c;
        f5.s();
        f5.i();
        f5.k(a3.f3408b);
    }

    @Override // Fb.o
    public final AbstractC0478b d() {
        return this.f3470d;
    }

    @Override // Yb.l, Db.d
    public final void f(double d9) {
        boolean z3 = this.f3475i;
        F f5 = this.f3469c;
        if (z3) {
            F(String.valueOf(d9));
        } else {
            ((A0.o) f5.f1255c).u(String.valueOf(d9));
        }
        if (this.f3474h.k) {
            return;
        }
        if (Double.isInfinite(d9) || Double.isNaN(d9)) {
            throw l.a(Double.valueOf(d9), ((A0.o) f5.f1255c).toString());
        }
    }

    @Override // Yb.l, Db.d
    public final void g(byte b8) {
        if (this.f3475i) {
            F(String.valueOf((int) b8));
        } else {
            this.f3469c.j(b8);
        }
    }

    @Override // Yb.l, Db.b
    public final void i(Cb.g descriptor, int i7, Ab.c serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (obj != null || this.f3474h.f3106f) {
            super.i(descriptor, i7, serializer, obj);
        }
    }

    @Override // Yb.l, Db.b
    public final boolean o(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.f3474h.f3101a;
    }

    @Override // Yb.l, Db.d
    public final Db.d p(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!x.a(descriptor)) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return this;
        }
        F eVar = this.f3469c;
        if (!(eVar instanceof e)) {
            eVar = new e((A0.o) eVar.f1255c, this.f3475i);
        }
        return new w(eVar, this.f3470d, this.f3471e, null);
    }

    @Override // Yb.l, Db.d
    public final void q(long j) {
        if (this.f3475i) {
            F(String.valueOf(j));
        } else {
            this.f3469c.m(j);
        }
    }

    @Override // Yb.l, Db.d
    public final void s() {
        this.f3469c.n("null");
    }

    @Override // Yb.l, Db.d
    public final void u(short s3) {
        if (this.f3475i) {
            F(String.valueOf((int) s3));
        } else {
            this.f3469c.o(s3);
        }
    }

    @Override // Yb.l, Db.d
    public final void v(Ab.c serializer, Object obj) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (serializer instanceof Ab.g) {
            AbstractC0478b abstractC0478b = this.f3470d;
            if (!abstractC0478b.f3081a.f3109i) {
                l.h(((Ab.g) serializer).getDescriptor(), abstractC0478b);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Any");
                J4.i.f((Ab.g) serializer, this, obj);
                throw null;
            }
        }
        serializer.serialize(this, obj);
    }

    @Override // Yb.l, Db.d
    public final void w(boolean z3) {
        if (this.f3475i) {
            F(String.valueOf(z3));
        } else {
            ((A0.o) this.f3469c.f1255c).u(String.valueOf(z3));
        }
    }

    @Override // Yb.l, Db.d
    public final void x(Cb.g enumDescriptor, int i7) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        F(enumDescriptor.e(i7));
    }

    @Override // Yb.l, Db.d
    public final void y(float f5) {
        boolean z3 = this.f3475i;
        F f10 = this.f3469c;
        if (z3) {
            F(String.valueOf(f5));
        } else {
            ((A0.o) f10.f1255c).u(String.valueOf(f5));
        }
        if (this.f3474h.k) {
            return;
        }
        if (Float.isInfinite(f5) || Float.isNaN(f5)) {
            throw l.a(Float.valueOf(f5), ((A0.o) f10.f1255c).toString());
        }
    }
}
