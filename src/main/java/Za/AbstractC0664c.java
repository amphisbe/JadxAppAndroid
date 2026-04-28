package Za;

import ab.C0723m;
import ab.InterfaceC0712b;
import db.InterfaceC3329d;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import ka.InterfaceC3811f;
import ka.InterfaceC3815j;
import ka.InterfaceC3817l;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import la.C3860g;
import la.C3865l;
import la.InterfaceC3861h;
import na.AbstractC4067e;

/* JADX INFO: renamed from: Za.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0664c {
    public static boolean A(InterfaceC0712b interfaceC0712b, InterfaceC3329d interfaceC3329d, InterfaceC3329d interfaceC3329d2) {
        if (interfaceC3329d == interfaceC3329d2) {
            return true;
        }
        B bN0 = interfaceC0712b.n0(interfaceC3329d);
        B bN02 = interfaceC0712b.n0(interfaceC3329d2);
        if (bN0 != null && bN02 != null) {
            return z(interfaceC0712b, bN0, bN02);
        }
        AbstractC0680t abstractC0680tO = interfaceC0712b.O(interfaceC3329d);
        AbstractC0680t abstractC0680tO2 = interfaceC0712b.O(interfaceC3329d2);
        if (abstractC0680tO == null || abstractC0680tO2 == null) {
            return false;
        }
        return z(interfaceC0712b, interfaceC0712b.G(abstractC0680tO), interfaceC0712b.G(abstractC0680tO2)) && z(interfaceC0712b, interfaceC0712b.h0(abstractC0680tO), interfaceC0712b.h0(abstractC0680tO2));
    }

    public static Z B(List list, X x3, InterfaceC3817l interfaceC3817l, ArrayList arrayList) {
        if (x3 == null) {
            a(1);
            throw null;
        }
        if (interfaceC3817l == null) {
            a(2);
            throw null;
        }
        if (arrayList == null) {
            a(3);
            throw null;
        }
        Z zC = C(list, x3, interfaceC3817l, arrayList, null);
        if (zC != null) {
            return zC;
        }
        throw new AssertionError("Substitution failed");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static Za.Z C(java.util.List r17, Za.X r18, ka.InterfaceC3817l r19, java.util.ArrayList r20, boolean[] r21) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Za.AbstractC0664c.C(java.util.List, Za.X, ka.l, java.util.ArrayList, boolean[]):Za.Z");
    }

    public static final K D(InterfaceC3861h annotations) {
        Intrinsics.checkNotNullParameter(annotations, "<this>");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        if (annotations.isEmpty()) {
            K.f8938b.getClass();
            return K.f8939c;
        }
        J j = K.f8938b;
        List listX = Yb.l.X(new C0672k(annotations));
        j.getClass();
        return J.k(listX);
    }

    public static final B F(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        e0 e0VarT0 = abstractC0685y.t0();
        if (e0VarT0 instanceof AbstractC0680t) {
            return ((AbstractC0680t) e0VarT0).f9012c;
        }
        if (e0VarT0 instanceof B) {
            return (B) e0VarT0;
        }
        throw new A0.f();
    }

    public static final B G(B b8, B abbreviatedType) {
        Intrinsics.checkNotNullParameter(b8, "<this>");
        Intrinsics.checkNotNullParameter(abbreviatedType, "abbreviatedType");
        return k(b8) ? b8 : new C0662a(b8, abbreviatedType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final e0 H(e0 e0Var, AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(e0Var, "<this>");
        if (e0Var instanceof d0) {
            return H(((d0) e0Var).Z(), abstractC0685y);
        }
        if (abstractC0685y == null || Intrinsics.areEqual(abstractC0685y, e0Var)) {
            return e0Var;
        }
        if (e0Var instanceof B) {
            return new E((B) e0Var, abstractC0685y);
        }
        if (e0Var instanceof AbstractC0680t) {
            return new C0682v((AbstractC0680t) e0Var, abstractC0685y);
        }
        throw new A0.f();
    }

    public static /* synthetic */ void a(int i7) {
        String str = i7 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i7 != 4 ? 3 : 2];
        switch (i7) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i7 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i7 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i7 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    public static final B b(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        e0 e0VarT0 = abstractC0685y.t0();
        B b8 = e0VarT0 instanceof B ? (B) e0VarT0 : null;
        if (b8 != null) {
            return b8;
        }
        throw new IllegalStateException(("This is should be simple type: " + abstractC0685y).toString());
    }

    public static final AbstractC0685y c(ArrayList arrayList, List list, ha.i iVar) {
        AbstractC0685y abstractC0685yJ = Z.e(new H(arrayList)).j((AbstractC0685y) K9.t.C0(list), f0.f8986e);
        if (abstractC0685yJ != null) {
            return abstractC0685yJ;
        }
        B bM = iVar.m();
        Intrinsics.checkNotNullExpressionValue(bM, "getDefaultBound(...)");
        return bM;
    }

    public static final InterfaceC3329d d(InterfaceC3329d receiver, HashSet hashSet) {
        InterfaceC3329d interfaceC3329dD;
        C0723m c0723m = C0723m.f9156a;
        P pI = c0723m.I(receiver);
        if (!hashSet.add(pI)) {
            return null;
        }
        ka.W receiver2 = com.bumptech.glide.d.G(pI);
        if (receiver2 != null) {
            Intrinsics.checkNotNullParameter(receiver2, "$receiver");
            InterfaceC3329d interfaceC3329dT = com.bumptech.glide.e.t(receiver2);
            interfaceC3329dD = d(interfaceC3329dT, hashSet);
            if (interfaceC3329dD == null) {
                return null;
            }
            boolean z3 = com.bumptech.glide.d.R(c0723m.I(interfaceC3329dT)) || ((interfaceC3329dT instanceof db.e) && com.bumptech.glide.d.X((db.e) interfaceC3329dT));
            if ((interfaceC3329dD instanceof db.e) && com.bumptech.glide.d.X((db.e) interfaceC3329dD) && com.bumptech.glide.d.W(receiver) && z3) {
                return c0723m.l(interfaceC3329dT);
            }
            if (!com.bumptech.glide.d.W(interfaceC3329dD)) {
                Intrinsics.checkNotNullParameter(receiver, "<this>");
                if ((receiver instanceof db.e) && com.bumptech.glide.d.U((db.e) receiver)) {
                    return c0723m.l(interfaceC3329dD);
                }
            }
        } else {
            if (!com.bumptech.glide.d.R(pI)) {
                return receiver;
            }
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof AbstractC0685y)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
            }
            B bI = La.i.i((AbstractC0685y) receiver);
            if (bI == null || (interfaceC3329dD = d(bI, hashSet)) == null) {
                return null;
            }
            if (com.bumptech.glide.d.W(receiver)) {
                return com.bumptech.glide.d.W(interfaceC3329dD) ? receiver : ((interfaceC3329dD instanceof db.e) && com.bumptech.glide.d.X((db.e) interfaceC3329dD)) ? receiver : c0723m.l(interfaceC3329dD);
            }
        }
        return interfaceC3329dD;
    }

    public static Y1.h e(Y1.h hVar, ka.V typeAliasDescriptor, List arguments) {
        Intrinsics.checkNotNullParameter(typeAliasDescriptor, "typeAliasDescriptor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        List parameters = ((AbstractC4067e) typeAliasDescriptor).f35103h.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        List list = parameters;
        ArrayList arrayList = new ArrayList(K9.q.k0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ka.W) it.next()).a());
        }
        return new Y1.h(15, hVar, typeAliasDescriptor, arguments, K9.F.H(K9.t.i1(arrayList, arguments)));
    }

    public static final e0 f(B lowerBound, B upperBound) {
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        return Intrinsics.areEqual(lowerBound, upperBound) ? lowerBound : new C0681u(lowerBound, upperBound);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final AbstractC0685y g(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        if (abstractC0685y instanceof d0) {
            return ((d0) abstractC0685y).k();
        }
        return null;
    }

    public static boolean h(O o9, db.e type, AbstractC0664c supertypesPolicy) {
        Intrinsics.checkNotNullParameter(o9, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(supertypesPolicy, "supertypesPolicy");
        InterfaceC0712b interfaceC0712b = (InterfaceC0712b) o9.f8949d;
        if ((interfaceC0712b.e0(type) && !interfaceC0712b.g(type)) || interfaceC0712b.K(type)) {
            return true;
        }
        o9.b();
        ArrayDeque arrayDeque = (ArrayDeque) o9.f8952g;
        Intrinsics.checkNotNull(arrayDeque);
        jb.j jVar = (jb.j) o9.f8953h;
        Intrinsics.checkNotNull(jVar);
        arrayDeque.push(type);
        while (!arrayDeque.isEmpty()) {
            if (jVar.b() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + K9.t.J0(jVar, null, null, null, null, 63)).toString());
            }
            db.e eVar = (db.e) arrayDeque.pop();
            Intrinsics.checkNotNull(eVar);
            if (jVar.add(eVar)) {
                boolean zG = interfaceC0712b.g(eVar);
                N n10 = N.f8943c;
                AbstractC0664c abstractC0664c = zG ? n10 : supertypesPolicy;
                if (Intrinsics.areEqual(abstractC0664c, n10)) {
                    abstractC0664c = null;
                }
                if (abstractC0664c == null) {
                    continue;
                } else {
                    Iterator it = interfaceC0712b.E0(interfaceC0712b.b(eVar)).iterator();
                    while (it.hasNext()) {
                        db.e eVarE = abstractC0664c.E(o9, (InterfaceC3329d) it.next());
                        if ((interfaceC0712b.e0(eVarE) && !interfaceC0712b.g(eVarE)) || interfaceC0712b.K(eVarE)) {
                            o9.a();
                            return true;
                        }
                        arrayDeque.add(eVarE);
                    }
                }
            }
        }
        o9.a();
        return false;
    }

    public static final e0 i(e0 e0Var, AbstractC0685y origin) {
        Intrinsics.checkNotNullParameter(e0Var, "<this>");
        Intrinsics.checkNotNullParameter(origin, "origin");
        return H(e0Var, g(origin));
    }

    public static boolean j(O o9, db.e eVar, db.g gVar) {
        InterfaceC0712b interfaceC0712b = (InterfaceC0712b) o9.f8949d;
        if (interfaceC0712b.g0(eVar)) {
            return true;
        }
        if (interfaceC0712b.g(eVar)) {
            return false;
        }
        if (o9.f8948c) {
            interfaceC0712b.r(eVar);
        }
        return interfaceC0712b.c0(interfaceC0712b.b(eVar), gVar);
    }

    public static final boolean k(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        e0 e0VarT0 = abstractC0685y.t0();
        return (e0VarT0 instanceof bb.i) || ((e0VarT0 instanceof AbstractC0680t) && (((AbstractC0680t) e0VarT0).x0() instanceof bb.i));
    }

    public static final boolean l(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        return abstractC0685y.t0() instanceof AbstractC0680t;
    }

    public static final B m(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        e0 e0VarT0 = abstractC0685y.t0();
        if (e0VarT0 instanceof AbstractC0680t) {
            return ((AbstractC0680t) e0VarT0).f9011b;
        }
        if (e0VarT0 instanceof B) {
            return (B) e0VarT0;
        }
        throw new A0.f();
    }

    public static final e0 n(e0 e0Var, boolean z3) {
        Intrinsics.checkNotNullParameter(e0Var, "<this>");
        C0677p c0677pM = C0667f.m(e0Var, z3);
        if (c0677pM != null) {
            return c0677pM;
        }
        B bO = o(e0Var);
        return bO != null ? bO : e0Var.u0(false);
    }

    public static final B o(e0 e0Var) {
        C0684x c0684x;
        P pH0 = e0Var.h0();
        C0684x c0684x2 = pH0 instanceof C0684x ? (C0684x) pH0 : null;
        if (c0684x2 == null) {
            return null;
        }
        LinkedHashSet<AbstractC0685y> linkedHashSet = c0684x2.f9019b;
        ArrayList typesToIntersect = new ArrayList(K9.q.k0(linkedHashSet, 10));
        boolean z3 = false;
        for (AbstractC0685y abstractC0685yN : linkedHashSet) {
            if (c0.e(abstractC0685yN)) {
                abstractC0685yN = n(abstractC0685yN.t0(), false);
                z3 = true;
            }
            typesToIntersect.add(abstractC0685yN);
        }
        if (z3) {
            AbstractC0685y abstractC0685yN2 = c0684x2.f9018a;
            if (abstractC0685yN2 == null) {
                abstractC0685yN2 = null;
            } else if (c0.e(abstractC0685yN2)) {
                abstractC0685yN2 = n(abstractC0685yN2.t0(), false);
            }
            Intrinsics.checkNotNullParameter(typesToIntersect, "typesToIntersect");
            typesToIntersect.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(typesToIntersect);
            linkedHashSet2.hashCode();
            c0684x = new C0684x(linkedHashSet2);
            c0684x.f9018a = abstractC0685yN2;
        } else {
            c0684x = null;
        }
        if (c0684x == null) {
            return null;
        }
        return c0684x.b();
    }

    public static final B p(B b8, List newArguments, K newAttributes) {
        Intrinsics.checkNotNullParameter(b8, "<this>");
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == b8.c0()) {
            return b8;
        }
        if (newArguments.isEmpty()) {
            return b8.w0(newAttributes);
        }
        if (!(b8 instanceof bb.i)) {
            return v(newAttributes, b8.h0(), newArguments, b8.m0());
        }
        bb.i iVar = (bb.i) b8;
        iVar.getClass();
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        String[] strArr = iVar.f11873g;
        return new bb.i(iVar.f11868b, iVar.f11869c, iVar.f11870d, newArguments, iVar.f11872f, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static AbstractC0685y q(AbstractC0685y abstractC0685y, List newArgumentsForUpperBound, InterfaceC3861h newAnnotations, int i7) {
        if ((i7 & 2) != 0) {
            newAnnotations = abstractC0685y.getAnnotations();
        }
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        Intrinsics.checkNotNullParameter(newArgumentsForUpperBound, "newArguments");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        Intrinsics.checkNotNullParameter(newArgumentsForUpperBound, "newArgumentsForUpperBound");
        if ((newArgumentsForUpperBound.isEmpty() || newArgumentsForUpperBound == abstractC0685y.b0()) && newAnnotations == abstractC0685y.getAnnotations()) {
            return abstractC0685y;
        }
        K kC0 = abstractC0685y.c0();
        if ((newAnnotations instanceof C3865l) && ((C3865l) newAnnotations).isEmpty()) {
            newAnnotations = C3860g.f34179a;
        }
        K kS = s(kC0, newAnnotations);
        e0 e0VarT0 = abstractC0685y.t0();
        if (e0VarT0 instanceof AbstractC0680t) {
            AbstractC0680t abstractC0680t = (AbstractC0680t) e0VarT0;
            return f(p(abstractC0680t.f9011b, newArgumentsForUpperBound, kS), p(abstractC0680t.f9012c, newArgumentsForUpperBound, kS));
        }
        if (e0VarT0 instanceof B) {
            return p((B) e0VarT0, newArgumentsForUpperBound, kS);
        }
        throw new A0.f();
    }

    public static /* synthetic */ B r(B b8, List list, K k, int i7) {
        if ((i7 & 1) != 0) {
            list = b8.b0();
        }
        if ((i7 & 2) != 0) {
            k = b8.c0();
        }
        return p(b8, list, k);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final Za.K s(Za.K r6, la.InterfaceC3861h r7) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Za.AbstractC0664c.s(Za.K, la.h):Za.K");
    }

    public static final B t(K attributes, InterfaceC3811f descriptor, List arguments) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        P pL = descriptor.l();
        Intrinsics.checkNotNullExpressionValue(pL, "getTypeConstructor(...)");
        return v(attributes, pL, arguments, false);
    }

    public static B u(B baseType, P constructor) {
        K annotations = baseType.c0();
        List arguments = baseType.b0();
        boolean zM0 = baseType.m0();
        Intrinsics.checkNotNullParameter(baseType, "baseType");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        return v(annotations, constructor, arguments, zM0);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007f A[PHI: r1
  0x007f: PHI (r1v10 Sa.o) = (r1v9 Sa.o), (r1v12 Sa.o) binds: [B:31:0x00b4, B:22:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static Za.B v(Za.K r7, Za.P r8, java.util.List r9, boolean r10) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Za.AbstractC0664c.v(Za.K, Za.P, java.util.List, boolean):Za.B");
    }

    public static final B w(Sa.o memberScope, K attributes, P constructor, List arguments, boolean z3) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        C c5 = new C(constructor, arguments, z3, memberScope, new C0665d(memberScope, attributes, constructor, arguments, z3));
        return attributes.isEmpty() ? c5 : new D(c5, attributes);
    }

    public static final B x(K attributes, P constructor, List arguments, boolean z3, Sa.o memberScope, W9.l refinedTypeFactory) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Intrinsics.checkNotNullParameter(refinedTypeFactory, "refinedTypeFactory");
        C c5 = new C(constructor, arguments, z3, memberScope, refinedTypeFactory);
        return attributes.isEmpty() ? c5 : new D(c5, attributes);
    }

    public static final AbstractC0685y y(ka.W w9) {
        Intrinsics.checkNotNullParameter(w9, "<this>");
        InterfaceC3817l interfaceC3817lD = w9.d();
        Intrinsics.checkNotNullExpressionValue(interfaceC3817lD, "getContainingDeclaration(...)");
        if (interfaceC3817lD instanceof InterfaceC3815j) {
            List parameters = ((InterfaceC3815j) interfaceC3817lD).l().getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            List list = parameters;
            ArrayList arrayList = new ArrayList(K9.q.k0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ka.W) it.next()).l());
            }
            List upperBounds = w9.getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            return c(arrayList, upperBounds, Pa.e.e(w9));
        }
        if (!(interfaceC3817lD instanceof InterfaceC3827v)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List typeParameters = ((InterfaceC3827v) interfaceC3817lD).getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        List list2 = typeParameters;
        ArrayList arrayList2 = new ArrayList(K9.q.k0(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ka.W) it2.next()).l());
        }
        List upperBounds2 = w9.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds2, "getUpperBounds(...)");
        return c(arrayList2, upperBounds2, Pa.e.e(w9));
    }

    public static boolean z(InterfaceC0712b interfaceC0712b, db.e eVar, db.e eVar2) {
        if (interfaceC0712b.t0(eVar) == interfaceC0712b.t0(eVar2) && interfaceC0712b.g(eVar) == interfaceC0712b.g(eVar2)) {
            if ((interfaceC0712b.s(eVar) == null) == (interfaceC0712b.s(eVar2) == null) && interfaceC0712b.c0(interfaceC0712b.b(eVar), interfaceC0712b.b(eVar2))) {
                if (interfaceC0712b.S(eVar, eVar2)) {
                    return true;
                }
                int iT0 = interfaceC0712b.t0(eVar);
                for (int i7 = 0; i7 < iT0; i7++) {
                    U uV = interfaceC0712b.v(eVar, i7);
                    U uV2 = interfaceC0712b.v(eVar2, i7);
                    if (interfaceC0712b.A0(uV) != interfaceC0712b.A0(uV2)) {
                        return false;
                    }
                    if (!interfaceC0712b.A0(uV) && (interfaceC0712b.d(uV) != interfaceC0712b.d(uV2) || !A(interfaceC0712b, interfaceC0712b.B0(uV), interfaceC0712b.B0(uV2)))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public abstract db.e E(O o9, InterfaceC3329d interfaceC3329d);
}
