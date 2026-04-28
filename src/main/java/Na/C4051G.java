package na;

import Za.AbstractC0685y;
import Za.X;
import Za.Z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import ka.C3802Q;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3799N;
import ka.InterfaceC3800O;
import ka.InterfaceC3803S;
import ka.InterfaceC3806a;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import ka.InterfaceC3819n;
import ka.InterfaceC3827v;
import la.C3859f;
import la.C3860g;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.G, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C4051G extends AbstractC4062S implements InterfaceC3800O {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ya.h f35058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public W9.a f35059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final EnumC3786A f35060i;
    public C3821p j;
    public Collection k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final InterfaceC3800O f35061l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final EnumC3808c f35062m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f35063n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f35064o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f35065p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f35066q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f35067r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List f35068s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C4082t f35069t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C4082t f35070u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList f35071v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public C4052H f35072w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C4053I f35073x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C4079q f35074y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C4079q f35075z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4051G(InterfaceC3817l interfaceC3817l, InterfaceC3800O interfaceC3800O, InterfaceC3861h interfaceC3861h, EnumC3786A enumC3786A, C3821p c3821p, boolean z3, Ia.f fVar, EnumC3808c enumC3808c, InterfaceC3803S interfaceC3803S, boolean z7, boolean z10, boolean z11, boolean z12, boolean z13) {
        super(interfaceC3817l, interfaceC3861h, fVar, null, interfaceC3803S);
        if (interfaceC3817l == null) {
            t0(0);
            throw null;
        }
        if (interfaceC3861h == null) {
            t0(1);
            throw null;
        }
        if (enumC3786A == null) {
            t0(2);
            throw null;
        }
        if (c3821p == null) {
            t0(3);
            throw null;
        }
        if (fVar == null) {
            t0(4);
            throw null;
        }
        if (enumC3808c == null) {
            t0(5);
            throw null;
        }
        if (interfaceC3803S == null) {
            t0(6);
            throw null;
        }
        this.f35057f = z3;
        this.k = null;
        this.f35068s = Collections.emptyList();
        this.f35060i = enumC3786A;
        this.j = c3821p;
        this.f35061l = interfaceC3800O == null ? this : interfaceC3800O;
        this.f35062m = enumC3808c;
        this.f35063n = z7;
        this.f35064o = z10;
        this.f35065p = z11;
        this.f35066q = z12;
        this.f35067r = z13;
    }

    public static C4051G G0(InterfaceC3811f interfaceC3811f, EnumC3786A enumC3786A, C3821p c3821p, boolean z3, Ia.f fVar, EnumC3808c enumC3808c, InterfaceC3803S interfaceC3803S) {
        C3859f c3859f = C3860g.f34179a;
        if (interfaceC3811f == null) {
            t0(7);
            throw null;
        }
        if (c3821p == null) {
            t0(10);
            throw null;
        }
        if (fVar == null) {
            t0(11);
            throw null;
        }
        if (interfaceC3803S != null) {
            return new C4051G(interfaceC3811f, null, c3859f, enumC3786A, c3821p, z3, fVar, enumC3808c, interfaceC3803S, false, false, false, false, false);
        }
        t0(13);
        throw null;
    }

    public static InterfaceC3827v I0(Z z3, InterfaceC3799N interfaceC3799N) {
        if (interfaceC3799N == null) {
            t0(31);
            throw null;
        }
        InterfaceC3827v interfaceC3827v = ((AbstractC4050F) interfaceC3799N).f35056l;
        if (interfaceC3827v != null) {
            return interfaceC3827v.b(z3);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void t0(int r11) {
        /*
            Method dump skipped, instruction units count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: na.C4051G.t0(int):void");
    }

    @Override // ka.Z
    public final boolean B() {
        return this.f35057f;
    }

    @Override // na.AbstractC4062S, ka.InterfaceC3807b
    public final C4082t C() {
        return this.f35070u;
    }

    @Override // ka.InterfaceC3800O
    public final C4079q E() {
        return this.f35075z;
    }

    @Override // ka.InterfaceC3809d
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public final C4051G G(InterfaceC3811f interfaceC3811f, EnumC3786A enumC3786A, C3821p c3821p) {
        EnumC3808c enumC3808c = EnumC3808c.f33991b;
        F0.L l9 = new F0.L(this);
        if (interfaceC3811f == null) {
            F0.L.a(0);
            throw null;
        }
        l9.f2658b = interfaceC3811f;
        l9.f2661e = null;
        l9.f2659c = enumC3786A;
        if (c3821p == null) {
            F0.L.a(8);
            throw null;
        }
        l9.f2660d = c3821p;
        l9.f2662f = enumC3808c;
        l9.f2657a = false;
        C4051G c4051gC = l9.c();
        if (c4051gC != null) {
            return c4051gC;
        }
        t0(42);
        throw null;
    }

    public C4051G H0(InterfaceC3817l interfaceC3817l, EnumC3786A enumC3786A, C3821p c3821p, InterfaceC3800O interfaceC3800O, EnumC3808c enumC3808c, Ia.f fVar) {
        C3802Q c3802q = InterfaceC3803S.f33984a;
        if (interfaceC3817l == null) {
            t0(32);
            throw null;
        }
        if (enumC3786A == null) {
            t0(33);
            throw null;
        }
        if (c3821p == null) {
            t0(34);
            throw null;
        }
        if (enumC3808c == null) {
            t0(35);
            throw null;
        }
        if (fVar == null) {
            t0(36);
            throw null;
        }
        InterfaceC3861h annotations = getAnnotations();
        boolean zIsConst = isConst();
        boolean zIsExternal = isExternal();
        return new C4051G(interfaceC3817l, interfaceC3800O, annotations, enumC3786A, c3821p, this.f35057f, fVar, enumC3808c, c3802q, this.f35063n, zIsConst, this.f35065p, zIsExternal, this.f35067r);
    }

    @Override // ka.InterfaceC3817l
    public final Object J(InterfaceC3819n interfaceC3819n, Object obj) {
        return interfaceC3819n.o(this, obj);
    }

    public final void J0(C4052H c4052h, C4053I c4053i, C4079q c4079q, C4079q c4079q2) {
        this.f35072w = c4052h;
        this.f35073x = c4053i;
        this.f35074y = c4079q;
        this.f35075z = c4079q2;
    }

    public final void K0(Ya.h hVar, W9.a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "compileTimeInitializerFactory", "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl", "setCompileTimeInitializer"));
        }
        this.f35059h = aVar;
        if (hVar == null) {
            hVar = (Ya.h) aVar.invoke();
        }
        this.f35058g = hVar;
    }

    @Override // ka.InterfaceC3831z
    public final boolean L() {
        return false;
    }

    public void L0(AbstractC0685y abstractC0685y) {
    }

    public final void M0(AbstractC0685y abstractC0685y, List list, C4082t c4082t, C4082t c4082t2, List list2) {
        if (abstractC0685y == null) {
            t0(17);
            throw null;
        }
        if (list == null) {
            t0(18);
            throw null;
        }
        if (list2 == null) {
            t0(19);
            throw null;
        }
        this.f35092e = abstractC0685y;
        this.f35071v = new ArrayList(list);
        this.f35070u = c4082t2;
        this.f35069t = c4082t;
        this.f35068s = list2;
    }

    @Override // ka.InterfaceC3807b
    public Object V(InterfaceC3806a interfaceC3806a) {
        throw null;
    }

    @Override // ka.InterfaceC3831z
    public final boolean W() {
        return this.f35065p;
    }

    @Override // ka.Z
    public final Na.g a0() {
        Ya.h hVar = this.f35058g;
        if (hVar != null) {
            return (Na.g) hVar.invoke();
        }
        return null;
    }

    @Override // ka.InterfaceC3807b
    public final Collection e() {
        Collection collectionEmptyList = this.k;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList != null) {
            return collectionEmptyList;
        }
        t0(41);
        throw null;
    }

    @Override // ka.InterfaceC3800O
    public final C4079q f0() {
        return this.f35074y;
    }

    @Override // ka.InterfaceC3807b
    public final List g0() {
        List list = this.f35068s;
        if (list != null) {
            return list;
        }
        t0(22);
        throw null;
    }

    @Override // ka.InterfaceC3800O
    public final C4052H getGetter() {
        return this.f35072w;
    }

    @Override // ka.InterfaceC3809d
    public final EnumC3808c getKind() {
        EnumC3808c enumC3808c = this.f35062m;
        if (enumC3808c != null) {
            return enumC3808c;
        }
        t0(39);
        throw null;
    }

    @Override // na.AbstractC4062S, ka.InterfaceC3807b
    public final AbstractC0685y getReturnType() {
        AbstractC0685y type = getType();
        if (type != null) {
            return type;
        }
        t0(23);
        throw null;
    }

    @Override // ka.InterfaceC3800O
    public final C4053I getSetter() {
        return this.f35073x;
    }

    @Override // na.AbstractC4062S, ka.InterfaceC3807b
    public final List getTypeParameters() {
        ArrayList arrayList = this.f35071v;
        if (arrayList != null) {
            return arrayList;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // ka.InterfaceC3820o
    public final C3821p getVisibility() {
        C3821p c3821p = this.j;
        if (c3821p != null) {
            return c3821p;
        }
        t0(25);
        throw null;
    }

    @Override // ka.InterfaceC3831z
    public final EnumC3786A h() {
        EnumC3786A enumC3786A = this.f35060i;
        if (enumC3786A != null) {
            return enumC3786A;
        }
        t0(24);
        throw null;
    }

    @Override // ka.Z
    public final boolean i0() {
        return this.f35063n;
    }

    @Override // ka.Z
    public boolean isConst() {
        return this.f35064o;
    }

    public boolean isExternal() {
        return this.f35066q;
    }

    @Override // ka.InterfaceC3800O
    public final ArrayList j() {
        ArrayList arrayList = new ArrayList(2);
        C4052H c4052h = this.f35072w;
        if (c4052h != null) {
            arrayList.add(c4052h);
        }
        C4053I c4053i = this.f35073x;
        if (c4053i != null) {
            arrayList.add(c4053i);
        }
        return arrayList;
    }

    @Override // ka.InterfaceC3809d
    public final void l0(Collection collection) {
        if (collection != null) {
            this.k = collection;
        } else {
            t0(40);
            throw null;
        }
    }

    @Override // ka.InterfaceC3800O
    public final boolean r() {
        return this.f35067r;
    }

    @Override // na.AbstractC4062S, ka.InterfaceC3807b
    public final C4082t z() {
        return this.f35069t;
    }

    @Override // ka.InterfaceC3805U
    public final InterfaceC3800O b(Z z3) {
        if (z3 == null) {
            t0(27);
            throw null;
        }
        if (z3.f8962a.f()) {
            return this;
        }
        F0.L l9 = new F0.L(this);
        X xG = z3.g();
        if (xG == null) {
            F0.L.a(15);
            throw null;
        }
        l9.f2663g = xG;
        l9.f2661e = a();
        return l9.c();
    }

    @Override // na.AbstractC4075m, na.AbstractC4074l, ka.InterfaceC3817l
    public final InterfaceC3800O a() {
        InterfaceC3800O interfaceC3800O = this.f35061l;
        InterfaceC3800O interfaceC3800OA = interfaceC3800O == this ? this : interfaceC3800O.a();
        if (interfaceC3800OA != null) {
            return interfaceC3800OA;
        }
        t0(38);
        throw null;
    }
}
