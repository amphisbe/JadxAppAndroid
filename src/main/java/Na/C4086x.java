package na;

import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.C0672k;
import Za.C0674m;
import Za.Z;
import Za.c0;
import Za.f0;
import ab.C0716f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ka.C3788C;
import ka.C3821p;
import ka.C3828w;
import ka.EnumC3786A;
import ka.EnumC3812g;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import ka.InterfaceC3818m;
import ka.InterfaceC3819n;
import ka.X;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4086x extends AbstractC4087y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC4087y f35188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z f35189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z f35190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f35191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f35192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0674m f35193f;

    public C4086x(AbstractC4087y abstractC4087y, Z z3) {
        this.f35188a = abstractC4087y;
        this.f35189b = z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void D(int r15) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: na.C4086x.D(int):void");
    }

    @Override // ka.InterfaceC3811f
    public final Sa.o H() {
        Sa.o oVarH = this.f35188a.H();
        if (oVarH != null) {
            return oVarH;
        }
        D(28);
        throw null;
    }

    @Override // ka.InterfaceC3811f
    public final X I() {
        X xI = this.f35188a.I();
        if (xI == null) {
            return null;
        }
        Aa.b transform = new Aa.b(this, 18);
        Intrinsics.checkNotNullParameter(transform, "transform");
        if (xI instanceof C3828w) {
            C3828w c3828w = (C3828w) xI;
            return new C3828w(c3828w.f34038a, (db.e) transform.invoke(c3828w.f34039b));
        }
        if (!(xI instanceof C3788C)) {
            throw new A0.f();
        }
        ArrayList<J9.j> arrayList = ((C3788C) xI).f33967a;
        ArrayList arrayList2 = new ArrayList(K9.q.k0(arrayList, 10));
        for (J9.j jVar : arrayList) {
            arrayList2.add(new J9.j((Ia.f) jVar.f4471a, transform.invoke((db.e) jVar.f4472b)));
        }
        return new C3788C(arrayList2);
    }

    @Override // ka.InterfaceC3817l
    public final Object J(InterfaceC3819n interfaceC3819n, Object obj) {
        return ((A4.i) interfaceC3819n).y(this, (StringBuilder) obj);
    }

    @Override // ka.InterfaceC3811f
    public final Sa.o K() {
        Pa.e.i(La.e.d(this.f35188a));
        Sa.o oVarK = k(C0716f.f9138a);
        if (oVarK != null) {
            return oVarK;
        }
        D(12);
        throw null;
    }

    @Override // ka.InterfaceC3831z
    public final boolean L() {
        return this.f35188a.L();
    }

    @Override // ka.InterfaceC3811f
    public final List M() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        D(17);
        throw null;
    }

    @Override // ka.InterfaceC3811f
    public final boolean O() {
        return this.f35188a.O();
    }

    @Override // ka.InterfaceC3811f
    public final Sa.o P(Za.X x3) {
        Pa.e.i(La.e.d(this));
        return i(x3, C0716f.f9138a);
    }

    @Override // ka.InterfaceC3811f
    public final boolean S() {
        return this.f35188a.S();
    }

    @Override // ka.InterfaceC3831z
    public final boolean W() {
        return this.f35188a.W();
    }

    @Override // ka.InterfaceC3811f
    public final Sa.o X() {
        Sa.o oVarX = this.f35188a.X();
        if (oVarX != null) {
            return oVarX;
        }
        D(15);
        throw null;
    }

    @Override // ka.InterfaceC3811f
    public final InterfaceC3811f Y() {
        return this.f35188a.Y();
    }

    public final Z Z() {
        if (this.f35190c == null) {
            Z z3 = this.f35189b;
            if (z3.f8962a.f()) {
                this.f35190c = z3;
            } else {
                List parameters = this.f35188a.l().getParameters();
                this.f35191d = new ArrayList(parameters.size());
                this.f35190c = AbstractC0664c.B(parameters, z3.g(), this, this.f35191d);
                this.f35192e = K9.t.z0(this.f35191d, new C4085w());
            }
        }
        return this.f35190c;
    }

    @Override // na.AbstractC4087y, ka.InterfaceC3811f, ka.InterfaceC3817l
    public final InterfaceC3811f a() {
        InterfaceC3811f interfaceC3811fA = this.f35188a.a();
        if (interfaceC3811fA != null) {
            return interfaceC3811fA;
        }
        D(21);
        throw null;
    }

    @Override // ka.InterfaceC3805U
    public final InterfaceC3818m b(Z z3) {
        if (z3 != null) {
            return z3.f8962a.f() ? this : new C4086x(this, Z.f(z3.g(), Z().g()));
        }
        D(23);
        throw null;
    }

    @Override // ka.InterfaceC3817l
    public final InterfaceC3817l d() {
        InterfaceC3817l interfaceC3817lD = this.f35188a.d();
        if (interfaceC3817lD != null) {
            return interfaceC3817lD;
        }
        D(22);
        throw null;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3814i
    public final Za.B f() {
        Za.K k;
        List listD = c0.d(l().getParameters());
        InterfaceC3861h annotations = getAnnotations();
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        if (annotations.isEmpty()) {
            Za.K.f8938b.getClass();
            k = Za.K.f8939c;
        } else {
            Za.J j = Za.K.f8938b;
            List listX = Yb.l.X(new C0672k(annotations));
            j.getClass();
            k = Za.J.k(listX);
        }
        return AbstractC0664c.w(K(), k, l(), listD, false);
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3815j
    public final List g() {
        Z();
        ArrayList arrayList = this.f35192e;
        if (arrayList != null) {
            return arrayList;
        }
        D(30);
        throw null;
    }

    @Override // la.InterfaceC3854a
    public final InterfaceC3861h getAnnotations() {
        InterfaceC3861h annotations = this.f35188a.getAnnotations();
        if (annotations != null) {
            return annotations;
        }
        D(19);
        throw null;
    }

    @Override // ka.InterfaceC3811f
    public final EnumC3812g getKind() {
        EnumC3812g kind = this.f35188a.getKind();
        if (kind != null) {
            return kind;
        }
        D(25);
        throw null;
    }

    @Override // ka.InterfaceC3817l
    public final Ia.f getName() {
        Ia.f name = this.f35188a.getName();
        if (name != null) {
            return name;
        }
        D(20);
        throw null;
    }

    @Override // ka.InterfaceC3818m
    public final InterfaceC3803S getSource() {
        return InterfaceC3803S.f33984a;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z, ka.InterfaceC3820o
    public final C3821p getVisibility() {
        C3821p visibility = this.f35188a.getVisibility();
        if (visibility != null) {
            return visibility;
        }
        D(27);
        throw null;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z
    public final EnumC3786A h() {
        EnumC3786A enumC3786AH = this.f35188a.h();
        if (enumC3786AH != null) {
            return enumC3786AH;
        }
        D(26);
        throw null;
    }

    @Override // na.AbstractC4087y
    public final Sa.o i(Za.X x3, C0716f c0716f) {
        Sa.o oVarI = this.f35188a.i(x3, c0716f);
        if (!this.f35189b.f8962a.f()) {
            return new Sa.t(oVarI, Z());
        }
        if (oVarI != null) {
            return oVarI;
        }
        D(7);
        throw null;
    }

    @Override // ka.InterfaceC3831z
    public final boolean isExternal() {
        return this.f35188a.isExternal();
    }

    @Override // ka.InterfaceC3811f
    public final boolean isInline() {
        return this.f35188a.isInline();
    }

    @Override // ka.InterfaceC3811f
    public final boolean isValue() {
        return this.f35188a.isValue();
    }

    @Override // na.AbstractC4087y
    public final Sa.o k(C0716f c0716f) {
        Sa.o oVarK = this.f35188a.k(c0716f);
        if (!this.f35189b.f8962a.f()) {
            return new Sa.t(oVarK, Z());
        }
        if (oVarK != null) {
            return oVarK;
        }
        D(14);
        throw null;
    }

    @Override // ka.InterfaceC3814i
    public final Za.P l() {
        Za.P pL = this.f35188a.l();
        if (this.f35189b.f8962a.f()) {
            if (pL != null) {
                return pL;
            }
            D(0);
            throw null;
        }
        if (this.f35193f == null) {
            Z Z2 = Z();
            Collection collectionE = pL.e();
            ArrayList arrayList = new ArrayList(collectionE.size());
            Iterator it = collectionE.iterator();
            while (it.hasNext()) {
                arrayList.add(Z2.j((AbstractC0685y) it.next(), f0.f8984c));
            }
            this.f35193f = new C0674m(this, this.f35191d, arrayList, Ya.l.f8686e);
        }
        C0674m c0674m = this.f35193f;
        if (c0674m != null) {
            return c0674m;
        }
        D(1);
        throw null;
    }

    @Override // ka.InterfaceC3811f
    public final Collection m() {
        Collection<C4070h> collectionM = this.f35188a.m();
        ArrayList arrayList = new ArrayList(collectionM.size());
        for (C4070h c4070h : collectionM) {
            C4070h c4070h2 = c4070h;
            c4070h2.getClass();
            C4080r c4080rL0 = c4070h2.L0(Z.f8961b);
            c4080rL0.f35136e = c4070h.E0();
            c4080rL0.z(c4070h2.h());
            c4080rL0.m(c4070h2.getVisibility());
            c4080rL0.l(c4070h2.getKind());
            c4080rL0.f35142m = false;
            arrayList.add(((C4070h) c4080rL0.f35153x.I0(c4080rL0)).b(Z()));
        }
        return arrayList;
    }

    @Override // ka.InterfaceC3811f
    public final Collection p() {
        Collection collectionP = this.f35188a.p();
        if (collectionP != null) {
            return collectionP;
        }
        D(31);
        throw null;
    }

    @Override // ka.InterfaceC3815j
    public final boolean q() {
        return this.f35188a.q();
    }

    @Override // ka.InterfaceC3811f
    public final boolean r0() {
        return this.f35188a.r0();
    }

    @Override // ka.InterfaceC3811f
    public final C4082t s0() {
        throw new UnsupportedOperationException();
    }

    @Override // ka.InterfaceC3811f
    public final C4070h t() {
        return this.f35188a.t();
    }
}
