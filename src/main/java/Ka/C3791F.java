package ka;

import Za.C0674m;
import a5.AbstractC0702b;
import aa.C0709e;
import aa.C0710f;
import ab.C0716f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import la.C3860g;
import la.InterfaceC3861h;
import na.AbstractC4071i;
import na.C4059O;
import na.C4070h;

/* JADX INFO: renamed from: ka.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3791F extends AbstractC4071i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f33973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f33974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0674m f33975i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3791F(Ya.o storageManager, InterfaceC3813h container, Ia.f name, boolean z3, int i7) {
        super(storageManager, container, name, InterfaceC3803S.f33984a);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f33973g = z3;
        C0710f c0710fO = S3.b.O(0, i7);
        ArrayList arrayList = new ArrayList(K9.q.k0(c0710fO, 10));
        Iterator it = c0710fO.iterator();
        while (((C0709e) it).f9131c) {
            int iNextInt = ((K9.C) it).nextInt();
            arrayList.add(C4059O.J0(this, Za.f0.f8984c, Ia.f.e("T" + iNextInt), iNextInt, storageManager));
        }
        this.f33974h = arrayList;
        this.f33975i = new C0674m(this, AbstractC0702b.j(this), AbstractC0702b.A(Pa.e.j(this).c().e()), storageManager);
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
    public final /* bridge */ /* synthetic */ Sa.o X() {
        return Sa.n.f7370b;
    }

    @Override // ka.InterfaceC3811f
    public final InterfaceC3811f Y() {
        return null;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3815j
    public final List g() {
        return this.f33974h;
    }

    @Override // la.InterfaceC3854a
    public final InterfaceC3861h getAnnotations() {
        return C3860g.f34179a;
    }

    @Override // ka.InterfaceC3811f
    public final EnumC3812g getKind() {
        return EnumC3812g.f34002a;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z, ka.InterfaceC3820o
    public final C3821p getVisibility() {
        C3821p PUBLIC = AbstractC3822q.f34021e;
        Intrinsics.checkNotNullExpressionValue(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z
    public final EnumC3786A h() {
        return EnumC3786A.f33962b;
    }

    @Override // na.AbstractC4071i, ka.InterfaceC3831z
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
    public final Sa.o k(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return Sa.n.f7370b;
    }

    @Override // ka.InterfaceC3814i
    public final Za.P l() {
        return this.f33975i;
    }

    @Override // ka.InterfaceC3811f
    public final Collection m() {
        return K9.y.f4884a;
    }

    @Override // ka.InterfaceC3811f
    public final Collection p() {
        return K9.w.f4882a;
    }

    @Override // ka.InterfaceC3815j
    public final boolean q() {
        return this.f33973g;
    }

    @Override // ka.InterfaceC3811f
    public final boolean r0() {
        return false;
    }

    @Override // ka.InterfaceC3811f
    public final C4070h t() {
        return null;
    }

    public final String toString() {
        return "class " + getName() + " (not found)";
    }
}
