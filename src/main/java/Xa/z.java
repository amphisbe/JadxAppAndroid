package xa;

import D2.F;
import Za.AbstractC0685y;
import Za.a0;
import Za.e0;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import ka.C3804T;
import ka.C3821p;
import ka.EnumC3786A;
import ka.InterfaceC3817l;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import na.AbstractC4081s;
import na.C4061Q;
import na.C4082t;
import qa.AbstractC4279A;
import qa.C4280B;
import qa.C4281C;
import sa.EnumC4419c;
import sa.InterfaceC4417a;
import va.C4538e;
import wa.C4568a;
import wa.C4570c;
import wa.InterfaceC4572e;
import ya.C4724a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class z extends Sa.p {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f38874m = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(z.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(z.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(z.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A5.e f38875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f38876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ya.c f38877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ya.i f38878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ya.e f38879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ya.j f38880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Ya.e f38881h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Ya.i f38882i;
    public final Ya.i j;
    public final Ya.i k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Ya.e f38883l;

    public z(A5.e c5, z zVar) {
        Intrinsics.checkNotNullParameter(c5, "c");
        this.f38875b = c5;
        this.f38876c = zVar;
        Ya.l lVar = ((C4568a) c5.f190b).f38600a;
        C4632v c4632v = new C4632v(this, 0);
        lVar.getClass();
        this.f38877d = new Ya.c(lVar, c4632v);
        C4568a c4568a = (C4568a) c5.f190b;
        Ya.l lVar2 = c4568a.f38600a;
        C4632v c4632v2 = new C4632v(this, 1);
        lVar2.getClass();
        this.f38878e = new Ya.i(lVar2, c4632v2);
        this.f38879f = c4568a.f38600a.b(new C4634x(this, 0));
        this.f38880g = c4568a.f38600a.c(new C4634x(this, 1));
        this.f38881h = c4568a.f38600a.b(new C4634x(this, 2));
        Ya.l lVar3 = c4568a.f38600a;
        C4632v c4632v3 = new C4632v(this, 2);
        lVar3.getClass();
        this.f38882i = new Ya.i(lVar3, c4632v3);
        Ya.l lVar4 = c4568a.f38600a;
        C4632v c4632v4 = new C4632v(this, 3);
        lVar4.getClass();
        this.j = new Ya.i(lVar4, c4632v4);
        Ya.l lVar5 = c4568a.f38600a;
        C4632v c4632v5 = new C4632v(this, 4);
        lVar5.getClass();
        this.k = new Ya.i(lVar5, c4632v5);
        this.f38883l = c4568a.f38600a.b(new C4634x(this, 3));
    }

    public static AbstractC0685y l(qa.w method, A5.e c5) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(c5, "c");
        Class<?> klass = ((Method) method.b()).getDeclaringClass();
        Intrinsics.checkNotNullExpressionValue(klass, "getDeclaringClass(...)");
        Intrinsics.checkNotNullParameter(klass, "klass");
        C4724a c4724aX = J4.i.x(a0.f8966b, klass.isAnnotation(), false, null, 6);
        return ((a2.f) c5.f194f).G(method.f(), c4724aX);
    }

    public static F u(A5.e eVar, AbstractC4081s function, List jValueParameters) {
        J9.j jVar;
        Ia.f fVar;
        boolean z3;
        Ia.f fVar2;
        Ia.f fVarE;
        A5.e c5 = eVar;
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(jValueParameters, "jValueParameters");
        Cb.j jVarH1 = K9.t.h1(jValueParameters);
        ArrayList arrayList = new ArrayList(K9.q.k0(jVarH1, 10));
        Iterator it = jVarH1.iterator();
        boolean z7 = false;
        boolean z10 = false;
        while (true) {
            K9.B b8 = (K9.B) it;
            if (!b8.f4857b.hasNext()) {
                return new F(K9.t.c1(arrayList), z10);
            }
            K9.A a3 = (K9.A) b8.next();
            int i7 = a3.f4854a;
            C4281C c4281c = (C4281C) a3.f4855b;
            C4570c c4570cU = com.facebook.appevents.i.u(c5, c4281c);
            C4724a c4724aX = J4.i.x(a0.f8966b, z7, z7, null, 7);
            boolean z11 = c4281c.f36402d;
            C4568a c4568a = (C4568a) c5.f190b;
            AbstractC4279A abstractC4279A = c4281c.f36399a;
            a2.f fVar3 = (a2.f) c5.f194f;
            na.z zVar = c4568a.f38612o;
            if (z11) {
                qa.h hVar = abstractC4279A instanceof qa.h ? (qa.h) abstractC4279A : null;
                if (hVar == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + c4281c);
                }
                e0 e0VarF = fVar3.F(hVar, c4724aX, true);
                jVar = new J9.j(e0VarF, zVar.f35195d.f(e0VarF));
                fVar = null;
            } else {
                fVar = null;
                jVar = new J9.j(fVar3.G(abstractC4279A, c4724aX), null);
            }
            AbstractC0685y abstractC0685y = (AbstractC0685y) jVar.f4471a;
            AbstractC0685y abstractC0685y2 = (AbstractC0685y) jVar.f4472b;
            if (Intrinsics.areEqual(function.getName().b(), "equals") && jValueParameters.size() == 1 && Intrinsics.areEqual(zVar.f35195d.o(), abstractC0685y)) {
                fVarE = Ia.f.e("other");
            } else {
                String str = c4281c.f36401c;
                Ia.f fVarD = str != null ? Ia.f.d(str) : fVar;
                if (fVarD == null) {
                    z10 = true;
                }
                if (fVarD == null) {
                    fVarE = Ia.f.e("p" + i7);
                    Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
                } else {
                    z3 = z10;
                    fVar2 = fVarD;
                    Intrinsics.checkNotNull(fVar2);
                    ArrayList arrayList2 = arrayList;
                    arrayList2.add(new C4061Q(function, null, i7, c4570cU, fVar2, abstractC0685y, false, false, false, abstractC0685y2, c4568a.j.a(c4281c)));
                    arrayList = arrayList2;
                    z7 = false;
                    z10 = z3;
                    c5 = eVar;
                }
            }
            z3 = z10;
            fVar2 = fVarE;
            Intrinsics.checkNotNull(fVar2);
            ArrayList arrayList22 = arrayList;
            arrayList22.add(new C4061Q(function, null, i7, c4570cU, fVar2, abstractC0685y, false, false, false, abstractC0685y2, c4568a.j.a(c4281c)));
            arrayList = arrayList22;
            z7 = false;
            z10 = z3;
            c5 = eVar;
        }
    }

    @Override // Sa.p, Sa.o
    public final Set a() {
        return (Set) U8.b.v(this.f38882i, f38874m[0]);
    }

    @Override // Sa.p, Sa.o
    public Collection b(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return !a().contains(name) ? K9.w.f4882a : (Collection) this.f38881h.invoke(name);
    }

    @Override // Sa.p, Sa.q
    public Collection c(Sa.f kindFilter, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return (Collection) this.f38877d.invoke();
    }

    @Override // Sa.p, Sa.o
    public Collection d(Ia.f name, EnumC4419c location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return !f().contains(name) ? K9.w.f4882a : (Collection) this.f38883l.invoke(name);
    }

    @Override // Sa.p, Sa.o
    public final Set e() {
        return (Set) U8.b.v(this.k, f38874m[2]);
    }

    @Override // Sa.p, Sa.o
    public final Set f() {
        return (Set) U8.b.v(this.j, f38874m[1]);
    }

    public abstract Set h(Sa.f fVar, Sa.l lVar);

    public abstract Set i(Sa.f fVar, Sa.l lVar);

    public void j(Ia.f name, ArrayList result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public abstract InterfaceC4613c k();

    public abstract void m(LinkedHashSet linkedHashSet, Ia.f fVar);

    public abstract void n(Ia.f fVar, ArrayList arrayList);

    public abstract Set o(Sa.f fVar);

    public abstract C4082t p();

    public abstract InterfaceC3817l q();

    public boolean r(C4538e c4538e) {
        Intrinsics.checkNotNullParameter(c4538e, "<this>");
        return true;
    }

    public abstract C4635y s(qa.w wVar, ArrayList arrayList, AbstractC0685y abstractC0685y, List list);

    /* JADX WARN: Type inference failed for: r4v5, types: [J9.g, java.lang.Object] */
    public final C4538e t(qa.w typeParameterOwner) {
        Intrinsics.checkNotNullParameter(typeParameterOwner, "method");
        A5.e eVar = this.f38875b;
        C4538e containingDeclaration = C4538e.U0(q(), com.facebook.appevents.i.u(eVar, typeParameterOwner), typeParameterOwner.c(), ((C4568a) eVar.f190b).j.a(typeParameterOwner), ((InterfaceC4613c) this.f38878e.invoke()).e(typeParameterOwner.c()) != null && ((ArrayList) typeParameterOwner.g()).isEmpty());
        Intrinsics.checkNotNullExpressionValue(containingDeclaration, "createJavaMethod(...)");
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(typeParameterOwner, "typeParameterOwner");
        A5.e eVar2 = new A5.e((C4568a) eVar.f190b, new Gb.y(eVar, containingDeclaration, typeParameterOwner, 0), eVar.f192d);
        ArrayList typeParameters = typeParameterOwner.getTypeParameters();
        ArrayList arrayList = new ArrayList(K9.q.k0(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            W wC = ((InterfaceC4572e) eVar2.f191c).c((C4280B) it.next());
            Intrinsics.checkNotNull(wC);
            arrayList.add(wC);
        }
        F fU = u(eVar2, containingDeclaration, typeParameterOwner.g());
        C4635y c4635yS = s(typeParameterOwner, arrayList, l(typeParameterOwner, eVar2), (List) fU.f1255c);
        C4082t c4082tP = p();
        K9.w wVar = K9.w.f4882a;
        C3804T c3804t = EnumC3786A.f33961a;
        boolean zIsAbstract = Modifier.isAbstract(((Method) typeParameterOwner.b()).getModifiers());
        boolean zIsFinal = true ^ Modifier.isFinal(((Method) typeParameterOwner.b()).getModifiers());
        c3804t.getClass();
        EnumC3786A enumC3786AA = C3804T.a(false, zIsAbstract, zIsFinal);
        C3821p c3821pY = J4.i.y(typeParameterOwner.e());
        K9.F.x();
        containingDeclaration.T0(null, c4082tP, wVar, c4635yS.f38872c, c4635yS.f38871b, c4635yS.f38870a, enumC3786AA, c3821pY, K9.x.f4883a);
        containingDeclaration.V0(false, fU.f1254b);
        if (c4635yS.f38873d.isEmpty()) {
            return containingDeclaration;
        }
        ((C4568a) eVar2.f190b).f38604e.getClass();
        throw new UnsupportedOperationException("Should not be called");
    }

    public String toString() {
        return "Lazy scope for " + q();
    }
}
