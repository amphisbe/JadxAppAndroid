package ia;

import J9.A;
import K9.C;
import K9.q;
import K9.t;
import K9.w;
import Sa.n;
import Sa.o;
import Za.P;
import Za.f0;
import aa.C0709e;
import aa.C0710f;
import ab.C0716f;
import ha.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ka.AbstractC3822q;
import ka.C3802Q;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3812g;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import ka.X;
import kotlin.jvm.internal.Intrinsics;
import la.C3860g;
import la.InterfaceC3861h;
import na.AbstractC4064b;
import na.C4059O;
import na.C4070h;
import r6.C4350b;

/* JADX INFO: renamed from: ia.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3686c extends AbstractC4064b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Ia.b f33241l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Ia.b f33242m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ya.l f33243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Wa.d f33244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f33245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f33246h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3685b f33247i;
    public final C3688e j;
    public final List k;

    static {
        Ia.c cVar = p.f32924l;
        Ia.f fVarE = Ia.f.e("Function");
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        f33241l = new Ia.b(cVar, fVarE);
        Ia.c cVar2 = p.f32923i;
        Ia.f fVarE2 = Ia.f.e("KFunction");
        Intrinsics.checkNotNullExpressionValue(fVarE2, "identifier(...)");
        f33242m = new Ia.b(cVar2, fVarE2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3686c(Ya.l storageManager, Wa.d containingDeclaration, k functionTypeKind, int i7) {
        super(storageManager, functionTypeKind.a(i7));
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(functionTypeKind, "functionTypeKind");
        this.f33243e = storageManager;
        this.f33244f = containingDeclaration;
        this.f33245g = functionTypeKind;
        this.f33246h = i7;
        this.f33247i = new C3685b(this);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(this, "containingClass");
        this.j = new C3688e(storageManager, this);
        ArrayList arrayList = new ArrayList();
        C0710f c0710f = new C0710f(1, i7, 1);
        ArrayList arrayList2 = new ArrayList(q.k0(c0710f, 10));
        Iterator it = c0710f.iterator();
        while (((C0709e) it).f9131c) {
            int iNextInt = ((C) it).nextInt();
            arrayList.add(C4059O.J0(this, f0.f8985d, Ia.f.e("P" + iNextInt), arrayList.size(), this.f33243e));
            arrayList2.add(A.f4453a);
        }
        arrayList.add(C4059O.J0(this, f0.f8986e, Ia.f.e("R"), arrayList.size(), this.f33243e));
        this.k = t.c1(arrayList);
        C4350b c4350b = EnumC3687d.f33248a;
        k functionTypeKind2 = this.f33245g;
        c4350b.getClass();
        Intrinsics.checkNotNullParameter(functionTypeKind2, "functionTypeKind");
        if (Intrinsics.areEqual(functionTypeKind2, C3690g.f33250c) || Intrinsics.areEqual(functionTypeKind2, C3693j.f33253c) || Intrinsics.areEqual(functionTypeKind2, C3691h.f33251c)) {
            return;
        }
        Intrinsics.areEqual(functionTypeKind2, C3692i.f33252c);
    }

    @Override // ka.InterfaceC3811f
    public final X I() {
        return null;
    }

    @Override // ka.InterfaceC3831z
    public final boolean L() {
        return false;
    }

    @Override // ka.InterfaceC3811f
    public final boolean O() {
        return false;
    }

    @Override // ka.InterfaceC3811f
    public final boolean S() {
        return false;
    }

    @Override // ka.InterfaceC3831z
    public final boolean W() {
        return false;
    }

    @Override // ka.InterfaceC3811f
    public final /* bridge */ /* synthetic */ o X() {
        return n.f7370b;
    }

    @Override // ka.InterfaceC3811f
    public final /* bridge */ /* synthetic */ InterfaceC3811f Y() {
        return null;
    }

    @Override // ka.InterfaceC3817l
    public final InterfaceC3817l d() {
        return this.f33244f;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3815j
    public final List g() {
        return this.k;
    }

    @Override // la.InterfaceC3854a
    public final InterfaceC3861h getAnnotations() {
        return C3860g.f34179a;
    }

    @Override // ka.InterfaceC3811f
    public final EnumC3812g getKind() {
        return EnumC3812g.f34003b;
    }

    @Override // ka.InterfaceC3818m
    public final InterfaceC3803S getSource() {
        C3802Q NO_SOURCE = InterfaceC3803S.f33984a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z, ka.InterfaceC3820o
    public final C3821p getVisibility() {
        C3821p PUBLIC = AbstractC3822q.f34021e;
        Intrinsics.checkNotNullExpressionValue(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z
    public final EnumC3786A h() {
        return EnumC3786A.f33965e;
    }

    @Override // ka.InterfaceC3831z
    public final boolean isExternal() {
        return false;
    }

    @Override // ka.InterfaceC3811f
    public final boolean isInline() {
        return false;
    }

    @Override // ka.InterfaceC3811f
    public final boolean isValue() {
        return false;
    }

    @Override // na.AbstractC4087y
    public final o k(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.j;
    }

    @Override // ka.InterfaceC3814i
    public final P l() {
        return this.f33247i;
    }

    @Override // ka.InterfaceC3811f
    public final /* bridge */ /* synthetic */ Collection m() {
        return w.f4882a;
    }

    @Override // ka.InterfaceC3811f
    public final /* bridge */ /* synthetic */ Collection p() {
        return w.f4882a;
    }

    @Override // ka.InterfaceC3815j
    public final boolean q() {
        return false;
    }

    @Override // ka.InterfaceC3811f
    public final boolean r0() {
        return false;
    }

    @Override // ka.InterfaceC3811f
    public final /* bridge */ /* synthetic */ C4070h t() {
        return null;
    }

    public final String toString() {
        String strB = getName().b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        return strB;
    }
}
