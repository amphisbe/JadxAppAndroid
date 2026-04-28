package na;

import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.Z;
import Za.f0;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ka.AbstractC3822q;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3803S;
import ka.InterfaceC3806a;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import ka.InterfaceC3819n;
import ka.InterfaceC3826u;
import ka.InterfaceC3827v;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;
import y6.u0;

/* JADX INFO: renamed from: na.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4081s extends AbstractC4075m implements InterfaceC3827v {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final EnumC3808c f35154A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public InterfaceC3827v f35155B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Map f35156C;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f35157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f35158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractC0685y f35159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f35160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C4082t f35161i;
    public C4082t j;
    public EnumC3786A k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C3821p f35162l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f35163m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f35164n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f35165o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f35166p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f35167q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f35168r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f35169s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f35170t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f35171u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f35172v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f35173w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Collection f35174x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public volatile Va.A f35175y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final InterfaceC3827v f35176z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4081s(Ia.f fVar, EnumC3808c enumC3808c, InterfaceC3817l interfaceC3817l, InterfaceC3827v interfaceC3827v, InterfaceC3803S interfaceC3803S, InterfaceC3861h interfaceC3861h) {
        super(interfaceC3817l, interfaceC3861h, fVar, interfaceC3803S);
        if (interfaceC3817l == null) {
            t0(0);
            throw null;
        }
        if (interfaceC3861h == null) {
            t0(1);
            throw null;
        }
        if (fVar == null) {
            t0(2);
            throw null;
        }
        if (enumC3808c == null) {
            t0(3);
            throw null;
        }
        if (interfaceC3803S == null) {
            t0(4);
            throw null;
        }
        this.f35162l = AbstractC3822q.f34025i;
        this.f35163m = false;
        this.f35164n = false;
        this.f35165o = false;
        this.f35166p = false;
        this.f35167q = false;
        this.f35168r = false;
        this.f35169s = false;
        this.f35170t = false;
        this.f35171u = false;
        this.f35172v = true;
        this.f35173w = false;
        this.f35174x = null;
        this.f35175y = null;
        this.f35155B = null;
        this.f35156C = null;
        this.f35176z = interfaceC3827v == null ? this : interfaceC3827v;
        this.f35154A = enumC3808c;
    }

    public static ArrayList J0(InterfaceC3827v containingDeclaration, List list, Z z3, boolean z7, boolean z10, boolean[] zArr) {
        if (list == null) {
            t0(30);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4061Q c4061q = (C4061Q) it.next();
            C4061Q c4061q2 = c4061q;
            AbstractC0685y type = c4061q2.getType();
            f0 f0Var = f0.f8985d;
            AbstractC0685y outType = z3.j(type, f0Var);
            AbstractC0685y abstractC0685y = c4061q.j;
            AbstractC0685y abstractC0685yJ = abstractC0685y == null ? null : z3.j(abstractC0685y, f0Var);
            if (outType == null) {
                return null;
            }
            if ((outType != c4061q2.getType() || abstractC0685y != abstractC0685yJ) && zArr != null) {
                zArr[0] = true;
            }
            Ka.g gVar = c4061q instanceof C4060P ? new Ka.g((List) ((C4060P) c4061q).f35087l.getValue(), 26) : null;
            C4061Q c4061q3 = z7 ? null : c4061q;
            InterfaceC3861h annotations = c4061q.getAnnotations();
            Ia.f name = c4061q.getName();
            boolean zG0 = c4061q.G0();
            InterfaceC3803S source = z10 ? c4061q.getSource() : InterfaceC3803S.f33984a;
            Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(outType, "outType");
            Intrinsics.checkNotNullParameter(source, "source");
            int i7 = c4061q.f35088f;
            boolean z11 = c4061q.f35090h;
            boolean z12 = c4061q.f35091i;
            arrayList.add(gVar == null ? new C4061Q(containingDeclaration, c4061q3, i7, annotations, name, outType, zG0, z11, z12, abstractC0685yJ, source) : new C4060P(containingDeclaration, c4061q3, i7, annotations, name, outType, zG0, z11, z12, abstractC0685yJ, source, gVar));
        }
        return arrayList;
    }

    public static /* synthetic */ void t0(int i7) {
        String str;
        int i9;
        switch (i7) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i9 = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i9 = 3;
                break;
        }
        Object[] objArr = new Object[i9];
        switch (i7) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i7) {
            case 9:
                objArr[1] = MobileAdsBridgeBase.initializeMethodName;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i7) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = MobileAdsBridgeBase.initializeMethodName;
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case 29:
            case 30:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(str2);
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // ka.InterfaceC3807b
    public final C4082t C() {
        return this.f35161i;
    }

    public final InterfaceC3827v F0(InterfaceC3811f interfaceC3811f, EnumC3786A enumC3786A, C3821p c3821p) {
        InterfaceC3827v interfaceC3827vBuild = p0().A(interfaceC3811f).z(enumC3786A).m(c3821p).l(EnumC3808c.f33991b).i().build();
        if (interfaceC3827vBuild != null) {
            return interfaceC3827vBuild;
        }
        t0(26);
        throw null;
    }

    @Override // ka.InterfaceC3809d
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public C4054J G(InterfaceC3811f interfaceC3811f, EnumC3786A enumC3786A, C3821p c3821p) {
        return (C4054J) F0(interfaceC3811f, enumC3786A, c3821p);
    }

    public abstract AbstractC4081s H0(Ia.f fVar, EnumC3808c enumC3808c, InterfaceC3817l interfaceC3817l, InterfaceC3827v interfaceC3827v, InterfaceC3803S interfaceC3803S, InterfaceC3861h interfaceC3861h);

    public AbstractC4081s I0(C4080r c4080r) {
        C4082t c4082t;
        C4082t c4082t2;
        AbstractC0685y abstractC0685yJ;
        if (c4080r == null) {
            t0(25);
            throw null;
        }
        boolean[] zArr = new boolean[1];
        InterfaceC3861h interfaceC3861hR = c4080r.f35148s != null ? com.bumptech.glide.d.r(getAnnotations(), c4080r.f35148s) : getAnnotations();
        InterfaceC3817l interfaceC3817l = c4080r.f35133b;
        InterfaceC3827v interfaceC3827v = c4080r.f35136e;
        EnumC3808c enumC3808c = c4080r.f35137f;
        Ia.f fVar = c4080r.f35141l;
        InterfaceC3803S source = c4080r.f35144o ? ((AbstractC4075m) (interfaceC3827v != null ? interfaceC3827v : a())).getSource() : InterfaceC3803S.f33984a;
        if (source == null) {
            t0(27);
            throw null;
        }
        AbstractC4081s abstractC4081sH0 = H0(fVar, enumC3808c, interfaceC3817l, interfaceC3827v, source, interfaceC3861hR);
        List typeParameters = c4080r.f35147r;
        if (typeParameters == null) {
            typeParameters = getTypeParameters();
        }
        zArr[0] = zArr[0] | (!typeParameters.isEmpty());
        ArrayList arrayList = new ArrayList(typeParameters.size());
        Z zC = AbstractC0664c.C(typeParameters, c4080r.f35132a, abstractC4081sH0, arrayList, zArr);
        if (zC == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!c4080r.f35139h.isEmpty()) {
            int i7 = 0;
            for (C4082t c4082t3 : c4080r.f35139h) {
                AbstractC0685y abstractC0685yJ2 = zC.j(c4082t3.getType(), f0.f8985d);
                if (abstractC0685yJ2 == null) {
                    return null;
                }
                int i9 = i7 + 1;
                arrayList2.add(u0.i(abstractC4081sH0, abstractC0685yJ2, ((Ta.a) c4082t3.F0()).D0(), c4082t3.getAnnotations(), i7));
                zArr[0] = zArr[0] | (abstractC0685yJ2 != c4082t3.getType());
                i7 = i9;
            }
        }
        C4082t c4082t4 = c4080r.f35140i;
        if (c4082t4 != null) {
            AbstractC0685y abstractC0685yJ3 = zC.j(c4082t4.getType(), f0.f8985d);
            if (abstractC0685yJ3 == null) {
                return null;
            }
            c4080r.f35140i.F0();
            C4082t c4082t5 = new C4082t(abstractC4081sH0, new Ta.b(abstractC4081sH0, abstractC0685yJ3), c4080r.f35140i.getAnnotations());
            zArr[0] = (abstractC0685yJ3 != c4080r.f35140i.getType()) | zArr[0];
            c4082t = c4082t5;
        } else {
            c4082t = null;
        }
        C4082t c4082t6 = c4080r.j;
        if (c4082t6 != null) {
            C4082t c4082tB = c4082t6.b(zC);
            if (c4082tB == null) {
                return null;
            }
            zArr[0] = zArr[0] | (c4082tB != c4080r.j);
            c4082t2 = c4082tB;
        } else {
            c4082t2 = null;
        }
        ArrayList arrayListJ0 = J0(abstractC4081sH0, c4080r.f35138g, zC, c4080r.f35145p, c4080r.f35144o, zArr);
        if (arrayListJ0 == null || (abstractC0685yJ = zC.j(c4080r.k, f0.f8986e)) == null) {
            return null;
        }
        boolean z3 = zArr[0] | (abstractC0685yJ != c4080r.k);
        zArr[0] = z3;
        if (!z3 && c4080r.f35152w) {
            return this;
        }
        abstractC4081sH0.K0(c4082t, c4082t2, arrayList2, arrayList, arrayListJ0, abstractC0685yJ, c4080r.f35134c, c4080r.f35135d);
        abstractC4081sH0.f35163m = this.f35163m;
        abstractC4081sH0.f35164n = this.f35164n;
        abstractC4081sH0.f35165o = this.f35165o;
        abstractC4081sH0.f35166p = this.f35166p;
        abstractC4081sH0.f35167q = this.f35167q;
        abstractC4081sH0.f35171u = this.f35171u;
        abstractC4081sH0.f35168r = this.f35168r;
        abstractC4081sH0.N0(this.f35172v);
        abstractC4081sH0.f35169s = c4080r.f35146q;
        abstractC4081sH0.f35170t = c4080r.f35149t;
        Boolean bool = c4080r.f35151v;
        abstractC4081sH0.O0(bool != null ? bool.booleanValue() : this.f35173w);
        if (!c4080r.f35150u.isEmpty() || this.f35156C != null) {
            LinkedHashMap linkedHashMap = c4080r.f35150u;
            Map map = this.f35156C;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (!linkedHashMap.containsKey(entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (linkedHashMap.size() == 1) {
                abstractC4081sH0.f35156C = Collections.singletonMap(linkedHashMap.keySet().iterator().next(), linkedHashMap.values().iterator().next());
            } else {
                abstractC4081sH0.f35156C = linkedHashMap;
            }
        }
        if (c4080r.f35143n || this.f35155B != null) {
            InterfaceC3827v interfaceC3827v2 = this.f35155B;
            if (interfaceC3827v2 == null) {
                interfaceC3827v2 = this;
            }
            abstractC4081sH0.f35155B = interfaceC3827v2.b(zC);
        }
        if (c4080r.f35142m && !a().e().isEmpty()) {
            if (c4080r.f35132a.f()) {
                Va.A a3 = this.f35175y;
                if (a3 != null) {
                    abstractC4081sH0.f35175y = a3;
                } else {
                    abstractC4081sH0.l0(e());
                }
            } else {
                abstractC4081sH0.f35175y = new Va.A(this, zC, 12);
            }
        }
        return abstractC4081sH0;
    }

    public Object J(InterfaceC3819n interfaceC3819n, Object obj) {
        return interfaceC3819n.h(this, obj);
    }

    public void K0(C4082t c4082t, C4082t c4082t2, List list, List list2, List list3, AbstractC0685y abstractC0685y, EnumC3786A enumC3786A, C3821p c3821p) {
        if (list == null) {
            t0(5);
            throw null;
        }
        if (list2 == null) {
            t0(6);
            throw null;
        }
        if (list3 == null) {
            t0(7);
            throw null;
        }
        if (c3821p == null) {
            t0(8);
            throw null;
        }
        this.f35157e = K9.t.c1(list2);
        this.f35158f = K9.t.c1(list3);
        this.f35159g = abstractC0685y;
        this.k = enumC3786A;
        this.f35162l = c3821p;
        this.f35161i = c4082t;
        this.j = c4082t2;
        this.f35160h = list;
        for (int i7 = 0; i7 < list2.size(); i7++) {
            W w9 = (W) list2.get(i7);
            if (w9.getIndex() != i7) {
                throw new IllegalStateException(w9 + " index is " + w9.getIndex() + " but position is " + i7);
            }
        }
        for (int i9 = 0; i9 < list3.size(); i9++) {
            C4061Q c4061q = (C4061Q) list3.get(i9);
            if (c4061q.f35088f != i9) {
                throw new IllegalStateException(c4061q + "index is " + c4061q.f35088f + " but position is " + i9);
            }
        }
    }

    @Override // ka.InterfaceC3831z
    public final boolean L() {
        return false;
    }

    public final C4080r L0(Z z3) {
        if (z3 != null) {
            return new C4080r(this, z3.g(), d(), h(), getVisibility(), getKind(), w(), g0(), this.f35161i, getReturnType());
        }
        t0(24);
        throw null;
    }

    public final void M0(InterfaceC3806a interfaceC3806a, Object obj) {
        if (this.f35156C == null) {
            this.f35156C = new LinkedHashMap();
        }
        this.f35156C.put(interfaceC3806a, obj);
    }

    public void N0(boolean z3) {
        this.f35172v = z3;
    }

    public void O0(boolean z3) {
        this.f35173w = z3;
    }

    public final void P0(Za.B b8) {
        if (b8 != null) {
            this.f35159g = b8;
        } else {
            t0(11);
            throw null;
        }
    }

    @Override // ka.InterfaceC3807b
    public boolean U() {
        return this.f35173w;
    }

    public Object V(InterfaceC3806a interfaceC3806a) {
        Map map = this.f35156C;
        if (map == null) {
            return null;
        }
        return map.get(interfaceC3806a);
    }

    @Override // ka.InterfaceC3831z
    public final boolean W() {
        return this.f35168r;
    }

    @Override // na.AbstractC4075m, na.AbstractC4074l, ka.InterfaceC3817l
    public InterfaceC3827v a() {
        InterfaceC3827v interfaceC3827v = this.f35176z;
        InterfaceC3827v interfaceC3827vA = interfaceC3827v == this ? this : interfaceC3827v.a();
        if (interfaceC3827vA != null) {
            return interfaceC3827vA;
        }
        t0(20);
        throw null;
    }

    public Collection e() {
        Va.A a3 = this.f35175y;
        if (a3 != null) {
            this.f35174x = (Collection) a3.invoke();
            this.f35175y = null;
        }
        Collection collectionEmptyList = this.f35174x;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList != null) {
            return collectionEmptyList;
        }
        t0(14);
        throw null;
    }

    @Override // ka.InterfaceC3827v
    public final InterfaceC3827v e0() {
        return this.f35155B;
    }

    @Override // ka.InterfaceC3807b
    public final List g0() {
        List list = this.f35160h;
        if (list != null) {
            return list;
        }
        t0(13);
        throw null;
    }

    @Override // ka.InterfaceC3809d
    public final EnumC3808c getKind() {
        EnumC3808c enumC3808c = this.f35154A;
        if (enumC3808c != null) {
            return enumC3808c;
        }
        t0(21);
        throw null;
    }

    public AbstractC0685y getReturnType() {
        return this.f35159g;
    }

    @Override // ka.InterfaceC3807b
    public final List getTypeParameters() {
        List list = this.f35157e;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // ka.InterfaceC3820o
    public final C3821p getVisibility() {
        C3821p c3821p = this.f35162l;
        if (c3821p != null) {
            return c3821p;
        }
        t0(16);
        throw null;
    }

    @Override // ka.InterfaceC3831z
    public final EnumC3786A h() {
        EnumC3786A enumC3786A = this.k;
        if (enumC3786A != null) {
            return enumC3786A;
        }
        t0(15);
        throw null;
    }

    public boolean isExternal() {
        return this.f35165o;
    }

    @Override // ka.InterfaceC3827v
    public final boolean isInfix() {
        if (this.f35164n) {
            return true;
        }
        Iterator it = a().e().iterator();
        while (it.hasNext()) {
            if (((InterfaceC3827v) it.next()).isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInline() {
        return this.f35166p;
    }

    @Override // ka.InterfaceC3827v
    public final boolean isOperator() {
        if (this.f35163m) {
            return true;
        }
        Iterator it = a().e().iterator();
        while (it.hasNext()) {
            if (((InterfaceC3827v) it.next()).isOperator()) {
                return true;
            }
        }
        return false;
    }

    public boolean isSuspend() {
        return this.f35171u;
    }

    @Override // ka.InterfaceC3827v
    public final boolean k0() {
        return this.f35169s;
    }

    public void l0(Collection collection) {
        if (collection == null) {
            t0(17);
            throw null;
        }
        this.f35174x = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((InterfaceC3827v) it.next()).o0()) {
                this.f35170t = true;
                return;
            }
        }
    }

    @Override // ka.InterfaceC3827v
    public final boolean o0() {
        return this.f35170t;
    }

    public InterfaceC3826u p0() {
        return L0(Z.f8961b);
    }

    public boolean s() {
        return this.f35167q;
    }

    @Override // ka.InterfaceC3807b
    public final List w() {
        List list = this.f35158f;
        if (list != null) {
            return list;
        }
        t0(19);
        throw null;
    }

    @Override // ka.InterfaceC3807b
    public final C4082t z() {
        return this.j;
    }

    @Override // ka.InterfaceC3805U
    public InterfaceC3827v b(Z z3) {
        if (z3 == null) {
            t0(22);
            throw null;
        }
        if (z3.f8962a.f()) {
            return this;
        }
        C4080r c4080rL0 = L0(z3);
        c4080rL0.f35136e = a();
        c4080rL0.f35144o = true;
        c4080rL0.f35152w = true;
        return c4080rL0.f35153x.I0(c4080rL0);
    }
}
