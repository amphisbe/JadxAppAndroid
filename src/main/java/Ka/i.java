package Ka;

import K9.w;
import Za.AbstractC0664c;
import Za.AbstractC0680t;
import Za.AbstractC0685y;
import Za.B;
import Za.C0662a;
import Za.C0677p;
import Za.C0684x;
import Za.C0686z;
import Za.P;
import Za.U;
import Za.c0;
import Za.e0;
import ba.z;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k6.AbstractC3777b;
import ka.AbstractC3822q;
import ka.C3791F;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.EnumC3812g;
import ka.InterfaceC3787B;
import ka.InterfaceC3792G;
import ka.InterfaceC3797L;
import ka.InterfaceC3800O;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3815j;
import ka.InterfaceC3817l;
import ka.InterfaceC3818m;
import ka.InterfaceC3831z;
import ka.V;
import ka.W;
import ka.Z;
import kotlin.jvm.internal.Intrinsics;
import la.EnumC3857d;
import la.InterfaceC3854a;
import la.InterfaceC3855b;
import m.AbstractC3879d;
import mb.v;
import na.C4052H;
import na.C4053I;
import na.C4061Q;
import na.C4070h;
import na.C4079q;
import na.C4082t;
import t.AbstractC4428f;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends f implements k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f4916f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f4917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J9.n f4918e;

    public i(m options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.f4917d = options;
        this.f4918e = C8.a.l(new g(this, 0));
    }

    public static void X(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0 || sb2.charAt(length - 1) != ' ') {
            sb2.append(' ');
        }
    }

    public static boolean j0(AbstractC0685y abstractC0685y) {
        if (S3.b.E(abstractC0685y)) {
            List listB0 = abstractC0685y.b0();
            if (!(listB0 instanceof Collection) || !listB0.isEmpty()) {
                Iterator it = listB0.iterator();
                while (it.hasNext()) {
                    if (((U) it.next()).c()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final void n(i iVar, InterfaceC3800O interfaceC3800O, StringBuilder sb2) {
        if (!iVar.r()) {
            m mVar = iVar.f4917d;
            z[] zVarArr = m.f4937X;
            if (!((Boolean) mVar.f4966g.a(mVar, zVarArr[5])).booleanValue()) {
                if (iVar.q().contains(j.f4924g)) {
                    iVar.y(sb2, interfaceC3800O, null);
                    C4079q c4079qF0 = interfaceC3800O.f0();
                    if (c4079qF0 != null) {
                        iVar.y(sb2, c4079qF0, EnumC3857d.f34165b);
                    }
                    C4079q c4079qE = interfaceC3800O.E();
                    if (c4079qE != null) {
                        iVar.y(sb2, c4079qE, EnumC3857d.j);
                    }
                    if (((r) mVar.H.a(mVar, zVarArr[32])) == r.f4994b) {
                        C4052H getter = interfaceC3800O.getGetter();
                        if (getter != null) {
                            iVar.y(sb2, getter, EnumC3857d.f34168e);
                        }
                        C4053I setter = interfaceC3800O.getSetter();
                        if (setter != null) {
                            iVar.y(sb2, setter, EnumC3857d.f34169f);
                            List listW = setter.w();
                            Intrinsics.checkNotNullExpressionValue(listW, "getValueParameters(...)");
                            C4061Q c4061q = (C4061Q) K9.t.T0(listW);
                            Intrinsics.checkNotNull(c4061q);
                            iVar.y(sb2, c4061q, EnumC3857d.f34172i);
                        }
                    }
                }
                List listG0 = interfaceC3800O.g0();
                Intrinsics.checkNotNullExpressionValue(listG0, "getContextReceiverParameters(...)");
                iVar.B(sb2, listG0);
                C3821p visibility = interfaceC3800O.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
                iVar.h0(visibility, sb2);
                iVar.N(sb2, iVar.q().contains(j.f4929n) && interfaceC3800O.isConst(), "const");
                iVar.K(interfaceC3800O, sb2);
                iVar.M(sb2, interfaceC3800O);
                iVar.S(sb2, interfaceC3800O);
                iVar.N(sb2, iVar.q().contains(j.f4930o) && interfaceC3800O.i0(), "lateinit");
                iVar.J(sb2, interfaceC3800O);
            }
            iVar.e0(interfaceC3800O, sb2, false);
            List typeParameters = interfaceC3800O.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            iVar.d0(typeParameters, sb2, true);
            iVar.V(sb2, interfaceC3800O);
        }
        iVar.P(interfaceC3800O, sb2, true);
        sb2.append(": ");
        AbstractC0685y type = interfaceC3800O.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        sb2.append(iVar.Y(type));
        iVar.W(sb2, interfaceC3800O);
        iVar.H(interfaceC3800O, sb2);
        List typeParameters2 = interfaceC3800O.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
        iVar.i0(sb2, typeParameters2);
    }

    public static EnumC3786A v(InterfaceC3831z interfaceC3831z) {
        if (interfaceC3831z instanceof InterfaceC3811f) {
            return ((InterfaceC3811f) interfaceC3831z).getKind() == EnumC3812g.f34003b ? EnumC3786A.f33965e : EnumC3786A.f33962b;
        }
        InterfaceC3817l interfaceC3817lD = interfaceC3831z.d();
        InterfaceC3811f interfaceC3811f = interfaceC3817lD instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3817lD : null;
        if (interfaceC3811f != null && (interfaceC3831z instanceof InterfaceC3809d)) {
            InterfaceC3809d interfaceC3809d = (InterfaceC3809d) interfaceC3831z;
            Collection collectionE = interfaceC3809d.e();
            Intrinsics.checkNotNullExpressionValue(collectionE, "getOverriddenDescriptors(...)");
            if (!collectionE.isEmpty() && interfaceC3811f.h() != EnumC3786A.f33962b) {
                return EnumC3786A.f33964d;
            }
            if (interfaceC3811f.getKind() != EnumC3812g.f34003b || Intrinsics.areEqual(interfaceC3809d.getVisibility(), AbstractC3822q.f34017a)) {
                return EnumC3786A.f33962b;
            }
            EnumC3786A enumC3786AH = interfaceC3809d.h();
            EnumC3786A enumC3786A = EnumC3786A.f33965e;
            return enumC3786AH == enumC3786A ? enumC3786A : EnumC3786A.f33964d;
        }
        return EnumC3786A.f33962b;
    }

    public final String A(Na.g gVar) {
        m mVar = this.f4917d;
        W9.l lVar = (W9.l) mVar.f4979v.a(mVar, m.f4937X[20]);
        if (lVar != null) {
            return (String) lVar.invoke(gVar);
        }
        if (gVar instanceof Na.b) {
            Iterable iterable = (Iterable) ((Na.b) gVar).f5978a;
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String strA = A((Na.g) it.next());
                if (strA != null) {
                    arrayList.add(strA);
                }
            }
            return K9.t.J0(arrayList, ", ", "{", "}", null, 56);
        }
        if (gVar instanceof Na.a) {
            return mb.u.X(x((InterfaceC3855b) ((Na.a) gVar).f5978a, null), "@");
        }
        if (!(gVar instanceof Na.s)) {
            return gVar.toString();
        }
        Na.r rVar = (Na.r) ((Na.s) gVar).f5978a;
        if (rVar instanceof Na.p) {
            return ((Na.p) rVar).f5987a + "::class";
        }
        if (!(rVar instanceof Na.q)) {
            throw new A0.f();
        }
        Na.q qVar = (Na.q) rVar;
        String strB = qVar.f5988a.f5976a.a().b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        Na.f fVar = qVar.f5988a;
        for (int i7 = 0; i7 < fVar.f5977b; i7++) {
            strB = com.mbridge.msdk.video.bt.component.e.f('>', "kotlin.Array<", strB);
        }
        return AbstractC3879d.m(strB, "::class");
    }

    public final void B(StringBuilder sb2, List list) {
        if (list.isEmpty()) {
            return;
        }
        sb2.append("context(");
        Iterator it = list.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            int i9 = i7 + 1;
            C4082t c4082t = (C4082t) it.next();
            y(sb2, c4082t, EnumC3857d.f34170g);
            AbstractC0685y type = c4082t.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb2.append(F(type));
            if (i7 == K9.p.e0(list)) {
                sb2.append(") ");
            } else {
                sb2.append(", ");
            }
            i7 = i9;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C(java.lang.StringBuilder r8, Za.B r9) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Ka.i.C(java.lang.StringBuilder, Za.B):void");
    }

    public final String D(String str) {
        int iOrdinal = s().ordinal();
        if (iOrdinal == 0) {
            return str;
        }
        if (iOrdinal == 1) {
            return AbstractC4549a.g("<font color=red><b>", str, "</b></font>");
        }
        throw new A0.f();
    }

    public final String E(String lowerRendered, String upperRendered, ha.i builtIns) {
        Intrinsics.checkNotNullParameter(lowerRendered, "lowerRendered");
        Intrinsics.checkNotNullParameter(upperRendered, "upperRendered");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        if (S3.b.N(lowerRendered, upperRendered)) {
            return mb.u.g0(upperRendered, "(", false) ? AbstractC4549a.g("(", lowerRendered, ")!") : lowerRendered.concat("!");
        }
        c cVarP = p();
        builtIns.getClass();
        InterfaceC3811f interfaceC3811fI = builtIns.i(ha.o.f32864C);
        Intrinsics.checkNotNullExpressionValue(interfaceC3811fI, "getCollection(...)");
        String strN0 = mb.u.n0(cVarP.a(interfaceC3811fI, this), "Collection");
        String strL = S3.b.L(lowerRendered, AbstractC3879d.m(strN0, "Mutable"), upperRendered, strN0, AbstractC3879d.m(strN0, "(Mutable)"));
        if (strL != null) {
            return strL;
        }
        String strL2 = S3.b.L(lowerRendered, AbstractC3879d.m(strN0, "MutableMap.MutableEntry"), upperRendered, AbstractC3879d.m(strN0, "Map.Entry"), AbstractC3879d.m(strN0, "(Mutable)Map.(Mutable)Entry"));
        if (strL2 != null) {
            return strL2;
        }
        c cVarP2 = p();
        InterfaceC3811f interfaceC3811fJ = builtIns.j("Array");
        Intrinsics.checkNotNullExpressionValue(interfaceC3811fJ, "getArray(...)");
        String strN02 = mb.u.n0(cVarP2.a(interfaceC3811fJ, this), "Array");
        StringBuilder sbB = AbstractC4428f.b(strN02);
        sbB.append(o("Array<"));
        String string = sbB.toString();
        StringBuilder sbB2 = AbstractC4428f.b(strN02);
        sbB2.append(o("Array<out "));
        String string2 = sbB2.toString();
        StringBuilder sbB3 = AbstractC4428f.b(strN02);
        sbB3.append(o("Array<(out) "));
        String strL3 = S3.b.L(lowerRendered, string, upperRendered, string2, sbB3.toString());
        if (strL3 != null) {
            return strL3;
        }
        return "(" + lowerRendered + ".." + upperRendered + ')';
    }

    public final String F(AbstractC0685y abstractC0685y) {
        String strY = Y(abstractC0685y);
        return ((!j0(abstractC0685y) || c0.e(abstractC0685y)) && !(abstractC0685y instanceof C0677p)) ? strY : com.mbridge.msdk.video.bt.component.e.f(')', "(", strY);
    }

    public final String G(Ia.e fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        List listE = fqName.e();
        Intrinsics.checkNotNullExpressionValue(listE, "pathSegments(...)");
        return o(S3.b.K(listE));
    }

    public final void H(Z z3, StringBuilder sb2) {
        Na.g gVarA0;
        String strA;
        m mVar = this.f4917d;
        if (!((Boolean) mVar.f4978u.a(mVar, m.f4937X[19])).booleanValue() || (gVarA0 = z3.a0()) == null || (strA = A(gVarA0)) == null) {
            return;
        }
        sb2.append(" = ");
        sb2.append(o(strA));
    }

    public final String I(String str) {
        int iOrdinal = s().ordinal();
        if (iOrdinal == 0) {
            return str;
        }
        if (iOrdinal != 1) {
            throw new A0.f();
        }
        m mVar = this.f4917d;
        return ((Boolean) mVar.f4958V.a(mVar, m.f4937X[47])).booleanValue() ? str : AbstractC4549a.g("<b>", str, "</b>");
    }

    public final void J(StringBuilder sb2, InterfaceC3809d interfaceC3809d) {
        if (q().contains(j.f4926i) && u() && interfaceC3809d.getKind() != EnumC3808c.f33990a) {
            sb2.append("/*");
            sb2.append(com.bumptech.glide.c.v(interfaceC3809d.getKind().name()));
            sb2.append("*/ ");
        }
    }

    public final void K(InterfaceC3831z interfaceC3831z, StringBuilder sb2) {
        N(sb2, interfaceC3831z.isExternal(), IVideoEventLogger.SET_SURFACE_TYPE_EXTERNAL);
        boolean z3 = false;
        N(sb2, q().contains(j.f4927l) && interfaceC3831z.W(), "expect");
        if (q().contains(j.f4928m) && interfaceC3831z.L()) {
            z3 = true;
        }
        N(sb2, z3, "actual");
    }

    public final void L(EnumC3786A enumC3786A, StringBuilder sb2, EnumC3786A enumC3786A2) {
        m mVar = this.f4917d;
        if (((Boolean) mVar.f4973p.a(mVar, m.f4937X[14])).booleanValue() || enumC3786A != enumC3786A2) {
            N(sb2, q().contains(j.f4922e), com.bumptech.glide.c.v(enumC3786A.name()));
        }
    }

    public final void M(StringBuilder sb2, InterfaceC3809d interfaceC3809d) {
        if (La.e.s(interfaceC3809d) && interfaceC3809d.h() == EnumC3786A.f33962b) {
            return;
        }
        m mVar = this.f4917d;
        if (((p) mVar.f4939B.a(mVar, m.f4937X[26])) == p.f4986a && interfaceC3809d.h() == EnumC3786A.f33964d && !interfaceC3809d.e().isEmpty()) {
            return;
        }
        EnumC3786A enumC3786AH = interfaceC3809d.h();
        Intrinsics.checkNotNullExpressionValue(enumC3786AH, "getModality(...)");
        L(enumC3786AH, sb2, v(interfaceC3809d));
    }

    public final void N(StringBuilder sb2, boolean z3, String str) {
        if (z3) {
            sb2.append(I(str));
            sb2.append(" ");
        }
    }

    public final String O(Ia.f name, boolean z3) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strO = o(S3.b.J(name));
        m mVar = this.f4917d;
        return (((Boolean) mVar.f4958V.a(mVar, m.f4937X[47])).booleanValue() && s() == u.f4997b && z3) ? AbstractC4549a.g("<b>", strO, "</b>") : strO;
    }

    public final void P(InterfaceC3817l interfaceC3817l, StringBuilder sb2, boolean z3) {
        Ia.f name = interfaceC3817l.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb2.append(O(name, z3));
    }

    public final void Q(StringBuilder sb2, AbstractC0685y abstractC0685y) {
        e0 e0VarT0 = abstractC0685y.t0();
        C0662a c0662a = e0VarT0 instanceof C0662a ? (C0662a) e0VarT0 : null;
        if (c0662a == null) {
            R(sb2, abstractC0685y);
            return;
        }
        m mVar = this.f4917d;
        z[] zVarArr = m.f4937X;
        boolean zBooleanValue = ((Boolean) mVar.f4954R.a(mVar, zVarArr[42])).booleanValue();
        B b8 = c0662a.f8963b;
        if (zBooleanValue) {
            R(sb2, b8);
            return;
        }
        R(sb2, c0662a.f8964c);
        if (((Boolean) mVar.f4953Q.a(mVar, zVarArr[41])).booleanValue()) {
            u uVarS = s();
            s sVar = u.f4997b;
            if (uVarS == sVar) {
                sb2.append("<font color=\"808080\"><i>");
            }
            sb2.append(" /* = ");
            R(sb2, b8);
            sb2.append(" */");
            if (s() == sVar) {
                sb2.append("</i></font>");
            }
        }
    }

    public final void R(StringBuilder sb2, AbstractC0685y abstractC0685y) {
        Ia.f fVarS;
        String strO;
        boolean z3 = abstractC0685y instanceof C0686z;
        m mVar = this.f4917d;
        if (z3 && mVar.n()) {
            Ya.i iVar = ((C0686z) abstractC0685y).f9024d;
            if (iVar.f8676c == Ya.k.f8681a || iVar.f8676c == Ya.k.f8682b) {
                sb2.append("<Not computed yet>");
                return;
            }
        }
        e0 e0VarT0 = abstractC0685y.t0();
        if (e0VarT0 instanceof AbstractC0680t) {
            sb2.append(((AbstractC0680t) e0VarT0).y0(this, this));
            return;
        }
        if (!(e0VarT0 instanceof B)) {
            throw new A0.f();
        }
        B b8 = (B) e0VarT0;
        if (Intrinsics.areEqual(b8, c0.f8970b) || (b8 != null && b8.h0() == c0.f8969a.f11868b)) {
            sb2.append("???");
            return;
        }
        if (b8 != null) {
            P pH0 = b8.h0();
            if ((pH0 instanceof bb.j) && ((bb.j) pH0).f11875a == bb.k.j) {
                if (!((Boolean) mVar.f4977t.a(mVar, m.f4937X[18])).booleanValue()) {
                    sb2.append("???");
                    return;
                }
                P pH02 = b8.h0();
                Intrinsics.checkNotNull(pH02, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                sb2.append(D(((bb.j) pH02).f11876b[0]));
                return;
            }
        }
        if (AbstractC0664c.k(b8)) {
            C(sb2, b8);
            return;
        }
        if (!j0(b8)) {
            C(sb2, b8);
            return;
        }
        int length = sb2.length();
        ((i) this.f4918e.getValue()).y(sb2, b8, null);
        boolean z7 = sb2.length() != length;
        AbstractC0685y abstractC0685yA = S3.b.A(b8);
        List listV = S3.b.v(b8);
        if (!listV.isEmpty()) {
            sb2.append("context(");
            Iterator it = listV.subList(0, K9.p.e0(listV)).iterator();
            while (it.hasNext()) {
                Q(sb2, (AbstractC0685y) it.next());
                sb2.append(", ");
            }
            Q(sb2, (AbstractC0685y) K9.t.L0(listV));
            sb2.append(") ");
        }
        boolean zF = S3.b.F(b8);
        boolean zM0 = b8.m0();
        boolean z10 = zM0 || (z7 && abstractC0685yA != null);
        if (z10) {
            if (zF) {
                sb2.insert(length, '(');
            } else {
                if (z7) {
                    AbstractC3777b.r(v.v0(sb2));
                    if (sb2.charAt(mb.u.L(sb2) - 1) != ')') {
                        sb2.insert(mb.u.L(sb2), "()");
                    }
                }
                sb2.append("(");
            }
        }
        N(sb2, zF, "suspend");
        if (abstractC0685yA != null) {
            boolean z11 = (j0(abstractC0685yA) && !abstractC0685yA.m0()) || S3.b.F(abstractC0685yA) || !abstractC0685yA.getAnnotations().isEmpty() || (abstractC0685yA instanceof C0677p);
            if (z11) {
                sb2.append("(");
            }
            Q(sb2, abstractC0685yA);
            if (z11) {
                sb2.append(")");
            }
            sb2.append(".");
        }
        sb2.append("(");
        Intrinsics.checkNotNullParameter(b8, "<this>");
        if (!S3.b.E(b8) || b8.getAnnotations().d(ha.o.f32904p) == null || b8.b0().size() > 1) {
            int i7 = 0;
            for (U typeProjection : S3.b.C(b8)) {
                int i9 = i7 + 1;
                if (i7 > 0) {
                    sb2.append(", ");
                }
                if (((Boolean) mVar.f4956T.a(mVar, m.f4937X[44])).booleanValue()) {
                    AbstractC0685y abstractC0685yB = typeProjection.b();
                    Intrinsics.checkNotNullExpressionValue(abstractC0685yB, "getType(...)");
                    fVarS = S3.b.s(abstractC0685yB);
                } else {
                    fVarS = null;
                }
                if (fVarS != null) {
                    sb2.append(O(fVarS, false));
                    sb2.append(": ");
                }
                Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
                StringBuilder sb3 = new StringBuilder();
                K9.t.H0(Yb.l.X(typeProjection), sb3, ", ", (112 & 4) != 0 ? "" : null, (112 & 8) != 0 ? "" : null, -1, "...", (112 & 64) != 0 ? null : new h(this, 0));
                String string = sb3.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb2.append(string);
                i7 = i9;
            }
        } else {
            sb2.append("???");
        }
        sb2.append(") ");
        int iOrdinal = s().ordinal();
        if (iOrdinal == 0) {
            strO = o("->");
        } else {
            if (iOrdinal != 1) {
                throw new A0.f();
            }
            strO = "&rarr;";
        }
        sb2.append(strO);
        sb2.append(" ");
        Intrinsics.checkNotNullParameter(b8, "<this>");
        S3.b.E(b8);
        AbstractC0685y abstractC0685yB2 = ((U) K9.t.L0(b8.b0())).b();
        Intrinsics.checkNotNullExpressionValue(abstractC0685yB2, "getType(...)");
        Q(sb2, abstractC0685yB2);
        if (z10) {
            sb2.append(")");
        }
        if (zM0) {
            sb2.append("?");
        }
    }

    public final void S(StringBuilder sb2, InterfaceC3809d interfaceC3809d) {
        if (q().contains(j.f4923f) && !interfaceC3809d.e().isEmpty()) {
            m mVar = this.f4917d;
            if (((p) mVar.f4939B.a(mVar, m.f4937X[26])) != p.f4987b) {
                N(sb2, true, "override");
                if (u()) {
                    sb2.append("/*");
                    sb2.append(interfaceC3809d.e().size());
                    sb2.append("*/ ");
                }
            }
        }
    }

    public final void T(Ia.c cVar, String str, StringBuilder sb2) {
        sb2.append(I(str));
        Ia.e eVarI = cVar.i();
        Intrinsics.checkNotNullExpressionValue(eVarI, "toUnsafe(...)");
        String strG = G(eVarI);
        if (strG.length() > 0) {
            sb2.append(" ");
            sb2.append(strG);
        }
    }

    public final void U(StringBuilder sb2, a2.f fVar) {
        a2.f fVar2 = (a2.f) fVar.f9078d;
        InterfaceC3815j interfaceC3815j = (InterfaceC3815j) fVar.f9076b;
        if (fVar2 != null) {
            U(sb2, fVar2);
            sb2.append('.');
            Ia.f name = interfaceC3815j.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            sb2.append(O(name, false));
        } else {
            P pL = interfaceC3815j.l();
            Intrinsics.checkNotNullExpressionValue(pL, "getTypeConstructor(...)");
            sb2.append(a0(pL));
        }
        sb2.append(Z((List) fVar.f9077c));
    }

    public final void V(StringBuilder sb2, InterfaceC3809d interfaceC3809d) {
        C4082t c4082tC = interfaceC3809d.C();
        if (c4082tC != null) {
            y(sb2, c4082tC, EnumC3857d.f34170g);
            AbstractC0685y type = c4082tC.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb2.append(F(type));
            sb2.append(".");
        }
    }

    public final void W(StringBuilder sb2, InterfaceC3809d interfaceC3809d) {
        C4082t c4082tC;
        m mVar = this.f4917d;
        if (((Boolean) mVar.f4943F.a(mVar, m.f4937X[30])).booleanValue() && (c4082tC = interfaceC3809d.C()) != null) {
            sb2.append(" on ");
            AbstractC0685y type = c4082tC.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb2.append(Y(type));
        }
    }

    public final String Y(AbstractC0685y type) {
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb2 = new StringBuilder();
        m mVar = this.f4917d;
        Q(sb2, (AbstractC0685y) ((W9.l) mVar.f4982y.a(mVar, m.f4937X[23])).invoke(type));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String Z(List typeArguments) {
        Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(o("<"));
        K9.t.H0(typeArguments, sb2, ", ", (112 & 4) != 0 ? "" : null, (112 & 8) != 0 ? "" : null, -1, "...", (112 & 64) != 0 ? null : new h(this, 0));
        sb2.append(o(">"));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // Ka.k
    public final void a() {
        this.f4917d.a();
    }

    public final String a0(P typeConstructor) {
        Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
        InterfaceC3814i klass = typeConstructor.d();
        if ((klass instanceof W) || (klass instanceof InterfaceC3811f) || (klass instanceof V)) {
            Intrinsics.checkNotNullParameter(klass, "klass");
            return bb.l.f(klass) ? klass.l().toString() : p().a(klass, this);
        }
        if (klass == null) {
            return typeConstructor instanceof C0684x ? ((C0684x) typeConstructor).g(d.f4902m) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + klass.getClass()).toString());
    }

    @Override // Ka.k
    public final void b() {
        this.f4917d.b();
    }

    public final void b0(W w9, StringBuilder sb2, boolean z3) {
        if (z3) {
            sb2.append(o("<"));
        }
        if (u()) {
            sb2.append("/*");
            sb2.append(w9.getIndex());
            sb2.append("*/ ");
        }
        N(sb2, w9.n(), "reified");
        String str = w9.getVariance().f8988a;
        boolean z7 = true;
        N(sb2, str.length() > 0, str);
        y(sb2, w9, null);
        P(w9, sb2, z3);
        int size = w9.getUpperBounds().size();
        if ((size > 1 && !z3) || size == 1) {
            AbstractC0685y abstractC0685y = (AbstractC0685y) w9.getUpperBounds().iterator().next();
            if (abstractC0685y == null) {
                ha.i.a(142);
                throw null;
            }
            if (!ha.i.x(abstractC0685y) || !abstractC0685y.m0()) {
                sb2.append(" : ");
                Intrinsics.checkNotNull(abstractC0685y);
                sb2.append(Y(abstractC0685y));
            }
        } else if (z3) {
            for (AbstractC0685y abstractC0685y2 : w9.getUpperBounds()) {
                if (abstractC0685y2 == null) {
                    ha.i.a(142);
                    throw null;
                }
                if (!ha.i.x(abstractC0685y2) || !abstractC0685y2.m0()) {
                    if (z7) {
                        sb2.append(" : ");
                    } else {
                        sb2.append(" & ");
                    }
                    Intrinsics.checkNotNull(abstractC0685y2);
                    sb2.append(Y(abstractC0685y2));
                    z7 = false;
                }
            }
        }
        if (z3) {
            sb2.append(o(">"));
        }
    }

    @Override // Ka.k
    public final void c(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.f4917d.c(cVar);
    }

    public final void c0(StringBuilder sb2, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b0((W) it.next(), sb2, false);
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
    }

    @Override // Ka.k
    public final void d() {
        this.f4917d.d();
    }

    public final void d0(List list, StringBuilder sb2, boolean z3) {
        m mVar = this.f4917d;
        if (((Boolean) mVar.f4980w.a(mVar, m.f4937X[21])).booleanValue() || list.isEmpty()) {
            return;
        }
        sb2.append(o("<"));
        c0(sb2, list);
        sb2.append(o(">"));
        if (z3) {
            sb2.append(" ");
        }
    }

    @Override // Ka.k
    public final void e() {
        this.f4917d.e();
    }

    public final void e0(Z z3, StringBuilder sb2, boolean z7) {
        if (z7 || !(z3 instanceof C4061Q)) {
            sb2.append(I(z3.B() ? "var" : "val"));
            sb2.append(" ");
        }
    }

    @Override // Ka.k
    public final Set f() {
        return this.f4917d.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f0(na.C4061Q r11, boolean r12, java.lang.StringBuilder r13, boolean r14) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Ka.i.f0(na.Q, boolean, java.lang.StringBuilder, boolean):void");
    }

    @Override // Ka.k
    public final void g() {
        this.f4917d.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g0(java.util.Collection r10, boolean r11, java.lang.StringBuilder r12) {
        /*
            r9 = this;
            Ka.m r0 = r9.f4917d
            ba.z[] r1 = Ka.m.f4937X
            r2 = 29
            r1 = r1[r2]
            Ka.l r2 = r0.f4942E
            java.lang.Object r0 = r2.a(r0, r1)
            Ka.q r0 = (Ka.q) r0
            int r0 = r0.ordinal()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L27
            if (r0 == r1) goto L25
            r11 = 2
            if (r0 != r11) goto L1f
        L1d:
            r11 = r2
            goto L28
        L1f:
            A0.f r10 = new A0.f
            r10.<init>()
            throw r10
        L25:
            if (r11 != 0) goto L1d
        L27:
            r11 = r1
        L28:
            int r0 = r10.size()
            Ka.e r3 = r9.t()
            r3.getClass()
            java.lang.String r3 = "builder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            java.lang.String r4 = "("
            r12.append(r4)
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
            r4 = r2
        L44:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto L7c
            int r5 = r4 + 1
            java.lang.Object r6 = r10.next()
            na.Q r6 = (na.C4061Q) r6
            Ka.e r7 = r9.t()
            r7.getClass()
            java.lang.String r7 = "parameter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            r9.f0(r6, r11, r12, r2)
            Ka.e r8 = r9.t()
            r8.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            int r6 = r0 + (-1)
            if (r4 == r6) goto L7a
            java.lang.String r4 = ", "
            r12.append(r4)
        L7a:
            r4 = r5
            goto L44
        L7c:
            Ka.e r10 = r9.t()
            r10.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            java.lang.String r10 = ")"
            r12.append(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Ka.i.g0(java.util.Collection, boolean, java.lang.StringBuilder):void");
    }

    @Override // Ka.k
    public final void h() {
        this.f4917d.h();
    }

    public final boolean h0(C3821p c3821p, StringBuilder sb2) {
        if (!q().contains(j.f4921d)) {
            return false;
        }
        m mVar = this.f4917d;
        z[] zVarArr = m.f4937X;
        if (((Boolean) mVar.f4971n.a(mVar, zVarArr[12])).booleanValue()) {
            c3821p = AbstractC3822q.f(c3821p.f34015a.c());
            Intrinsics.checkNotNullExpressionValue(c3821p, "toDescriptorVisibility(...)");
        }
        if (!((Boolean) mVar.f4972o.a(mVar, zVarArr[13])).booleanValue() && Intrinsics.areEqual(c3821p, AbstractC3822q.j)) {
            return false;
        }
        sb2.append(I(c3821p.f34015a.b()));
        sb2.append(" ");
        return true;
    }

    @Override // Ka.k
    public final void i(Set set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f4917d.i(set);
    }

    public final void i0(StringBuilder sb2, List list) {
        m mVar = this.f4917d;
        if (((Boolean) mVar.f4980w.a(mVar, m.f4937X[21])).booleanValue()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            W w9 = (W) it.next();
            List upperBounds = w9.getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            for (AbstractC0685y abstractC0685y : K9.t.x0(upperBounds, 1)) {
                StringBuilder sb3 = new StringBuilder();
                Ia.f name = w9.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                sb3.append(O(name, false));
                sb3.append(" : ");
                Intrinsics.checkNotNull(abstractC0685y);
                sb3.append(Y(abstractC0685y));
                arrayList.add(sb3.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb2.append(" ");
        sb2.append(I("where"));
        sb2.append(" ");
        K9.t.H0(arrayList, sb2, ", ", (112 & 4) != 0 ? "" : null, (112 & 8) != 0 ? "" : null, -1, "...", (112 & 64) != 0 ? null : null);
    }

    @Override // Ka.k
    public final void j(LinkedHashSet linkedHashSet) {
        Intrinsics.checkNotNullParameter(linkedHashSet, "<set-?>");
        this.f4917d.j(linkedHashSet);
    }

    @Override // Ka.k
    public final void k() {
        this.f4917d.k();
    }

    @Override // Ka.k
    public final void l(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "<set-?>");
        this.f4917d.l(qVar);
    }

    @Override // Ka.k
    public final void m() {
        Intrinsics.checkNotNullParameter(u.f4997b, "<set-?>");
        this.f4917d.m();
    }

    public final String o(String str) {
        return s().a(str);
    }

    public final c p() {
        m mVar = this.f4917d;
        return (c) mVar.f4961b.a(mVar, m.f4937X[0]);
    }

    public final Set q() {
        m mVar = this.f4917d;
        return (Set) mVar.f4964e.a(mVar, m.f4937X[3]);
    }

    public final boolean r() {
        m mVar = this.f4917d;
        return ((Boolean) mVar.f4965f.a(mVar, m.f4937X[4])).booleanValue();
    }

    public final u s() {
        m mVar = this.f4917d;
        return (u) mVar.f4941D.a(mVar, m.f4937X[28]);
    }

    public final e t() {
        m mVar = this.f4917d;
        return (e) mVar.f4940C.a(mVar, m.f4937X[27]);
    }

    public final boolean u() {
        m mVar = this.f4917d;
        return ((Boolean) mVar.j.a(mVar, m.f4937X[8])).booleanValue();
    }

    public final String w(InterfaceC3817l declarationDescriptor) {
        InterfaceC3817l interfaceC3817lD;
        Intrinsics.checkNotNullParameter(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb2 = new StringBuilder();
        declarationDescriptor.J(new A4.i(this, 17), sb2);
        m mVar = this.f4917d;
        l lVar = mVar.f4962c;
        z[] zVarArr = m.f4937X;
        if (((Boolean) lVar.a(mVar, zVarArr[1])).booleanValue() && !(declarationDescriptor instanceof InterfaceC3792G) && !(declarationDescriptor instanceof InterfaceC3797L) && (interfaceC3817lD = declarationDescriptor.d()) != null && !(interfaceC3817lD instanceof InterfaceC3787B)) {
            sb2.append(" ");
            String str = "defined in";
            Intrinsics.checkNotNullParameter("defined in", PglCryptUtils.KEY_MESSAGE);
            int iOrdinal = s().ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    throw new A0.f();
                }
                str = "<i>defined in</i>";
            }
            sb2.append(str);
            sb2.append(" ");
            Ia.e eVarG = La.e.g(interfaceC3817lD);
            Intrinsics.checkNotNullExpressionValue(eVarG, "getFqName(...)");
            sb2.append(eVarG.f4111a.isEmpty() ? "root package" : G(eVarG));
            if (((Boolean) mVar.f4963d.a(mVar, zVarArr[2])).booleanValue() && (interfaceC3817lD instanceof InterfaceC3792G) && (declarationDescriptor instanceof InterfaceC3818m)) {
                ((InterfaceC3818m) declarationDescriptor).getSource().a();
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String x(InterfaceC3855b annotation, EnumC3857d enumC3857d) {
        C4070h c4070hT;
        List listW;
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        if (enumC3857d != null) {
            sb2.append(enumC3857d.f34173a + ':');
        }
        AbstractC0685y type = annotation.getType();
        sb2.append(Y(type));
        m mVar = this.f4917d;
        z[] zVarArr = m.f4937X;
        z zVar = zVarArr[38];
        l lVar = mVar.f4950N;
        if (((a) lVar.a(mVar, zVar)).f4887a) {
            Map mapA = annotation.a();
            List list = null;
            InterfaceC3811f interfaceC3811fD = ((Boolean) mVar.f4945I.a(mVar, zVarArr[33])).booleanValue() ? Pa.e.d(annotation) : null;
            if (interfaceC3811fD != null && (c4070hT = interfaceC3811fD.t()) != null && (listW = c4070hT.w()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listW) {
                    if (((C4061Q) obj).G0()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(K9.q.k0(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C4061Q) it.next()).getName());
                }
                list = arrayList2;
            }
            if (list == null) {
                list = w.f4882a;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (!mapA.containsKey((Ia.f) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(K9.q.k0(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((Ia.f) it2.next()).b() + " = ...");
            }
            Set<Map.Entry> setEntrySet = mapA.entrySet();
            ArrayList arrayList5 = new ArrayList(K9.q.k0(setEntrySet, 10));
            for (Map.Entry entry : setEntrySet) {
                Ia.f fVar = (Ia.f) entry.getKey();
                Na.g gVar = (Na.g) entry.getValue();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(fVar.b());
                sb3.append(" = ");
                sb3.append(!list.contains(fVar) ? A(gVar) : "...");
                arrayList5.add(sb3.toString());
            }
            List listX0 = K9.t.X0(K9.t.Q0(arrayList5, arrayList4));
            if (((a) lVar.a(mVar, m.f4937X[38])).f4888b || !listX0.isEmpty()) {
                K9.t.H0(listX0, sb2, ", ", (112 & 4) != 0 ? "" : "(", (112 & 8) != 0 ? "" : ")", -1, "...", (112 & 64) != 0 ? null : null);
            }
        }
        if (u() && (AbstractC0664c.k(type) || (type.h0().d() instanceof C3791F))) {
            sb2.append(" /* annotation class not found */");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void y(StringBuilder sb2, InterfaceC3854a interfaceC3854a, EnumC3857d enumC3857d) {
        if (q().contains(j.f4924g)) {
            boolean z3 = interfaceC3854a instanceof AbstractC0685y;
            m mVar = this.f4917d;
            Set setF = z3 ? mVar.f() : (Set) mVar.f4947K.a(mVar, m.f4937X[35]);
            W9.l lVar = (W9.l) mVar.f4949M.a(mVar, m.f4937X[37]);
            for (InterfaceC3855b interfaceC3855b : interfaceC3854a.getAnnotations()) {
                if (!K9.t.v0(setF, interfaceC3855b.b()) && !Intrinsics.areEqual(interfaceC3855b.b(), ha.o.f32906r) && (lVar == null || ((Boolean) lVar.invoke(interfaceC3855b)).booleanValue())) {
                    sb2.append(x(interfaceC3855b, enumC3857d));
                    if (((Boolean) mVar.f4946J.a(mVar, m.f4937X[34])).booleanValue()) {
                        sb2.append('\n');
                        Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
                    } else {
                        sb2.append(" ");
                    }
                }
            }
        }
    }

    public final void z(InterfaceC3815j interfaceC3815j, StringBuilder sb2) {
        List listG = interfaceC3815j.g();
        Intrinsics.checkNotNullExpressionValue(listG, "getDeclaredTypeParameters(...)");
        List parameters = interfaceC3815j.l().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        if (u() && interfaceC3815j.q() && parameters.size() > listG.size()) {
            sb2.append(" /*captured type parameters: ");
            c0(sb2, parameters.subList(listG.size(), parameters.size()));
            sb2.append("*/");
        }
    }
}
