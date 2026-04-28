package ja;

import K9.t;
import K9.w;
import K9.y;
import Va.A;
import Xa.v;
import Za.B;
import Za.C0686z;
import Za.X;
import Za.Z;
import ba.z;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import ka.EnumC3786A;
import ka.EnumC3812g;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import la.InterfaceC3861h;
import ma.InterfaceC3927b;
import ma.InterfaceC3929d;
import na.AbstractC4081s;
import na.C4054J;
import na.C4061Q;
import na.C4070h;
import na.C4072j;
import na.C4080r;
import sa.EnumC4419c;
import xa.C4619i;
import xa.C4624n;

/* JADX INFO: renamed from: ja.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3728p implements InterfaceC3927b, InterfaceC3929d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ z[] f33490h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C3728p.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C3728p.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C3728p.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final na.z f33491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ya.i f33492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f33493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ya.i f33494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ya.e f33495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ya.i f33496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ya.e f33497g;

    public C3728p(na.z moduleDescriptor, Ya.l storageManager, Ka.g settingsComputation) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(settingsComputation, "settingsComputation");
        this.f33491a = moduleDescriptor;
        this.f33492b = new Ya.i(storageManager, settingsComputation);
        C4072j c4072j = new C4072j(new C3726n(moduleDescriptor, new Ia.c("java.io"), 0), Ia.f.e("Serializable"), EnumC3786A.f33965e, EnumC3812g.f34003b, Yb.l.X(new C0686z(storageManager, new C3723k(this, 1))), storageManager);
        c4072j.b0(Sa.n.f7370b, y.f4884a, null);
        B bF = c4072j.f();
        Intrinsics.checkNotNullExpressionValue(bF, "getDefaultType(...)");
        this.f33493c = bF;
        this.f33494d = new Ya.i(storageManager, new A(9, this, storageManager));
        this.f33495e = new Ya.e(storageManager, new ConcurrentHashMap(3, 1.0f, 2), new Ya.f(), 0);
        this.f33496f = new Ya.i(storageManager, new C3723k(this, 0));
        this.f33497g = storageManager.b(new C3724l(this, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e4 A[EDGE_INSN: B:141:0x01e4->B:64:0x01e4 BREAK  A[LOOP:3: B:77:0x0216->B:82:0x0236]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0271  */
    @Override // ma.InterfaceC3927b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Collection a(Ia.f r17, ka.InterfaceC3811f r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 943
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ja.C3728p.a(Ia.f, ka.f):java.util.Collection");
    }

    @Override // ma.InterfaceC3927b
    public final Collection b(InterfaceC3811f classDescriptor) {
        InterfaceC3811f interfaceC3811fB;
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        EnumC3812g kind = classDescriptor.getKind();
        EnumC3812g enumC3812g = EnumC3812g.f34002a;
        w wVar = w.f4882a;
        if (kind != enumC3812g) {
            return wVar;
        }
        g().getClass();
        C4619i c4619iF = f(classDescriptor);
        if (c4619iF == null || (interfaceC3811fB = C3717e.b(Pa.e.g(c4619iF), C3714b.f33445f)) == null) {
            return wVar;
        }
        Z zC = J4.i.b(interfaceC3811fB, c4619iF).c();
        List list = (List) c4619iF.f38818q.f38841q.invoke();
        ArrayList<C4070h> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C4070h c4070h = (C4070h) next;
            C4070h c4070h2 = c4070h;
            if (c4070h2.getVisibility().f34015a.f34014b) {
                Collection collectionM = interfaceC3811fB.m();
                Intrinsics.checkNotNullExpressionValue(collectionM, "getConstructors(...)");
                Collection<C4070h> collection = collectionM;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    for (C4070h c4070h3 : collection) {
                        Intrinsics.checkNotNull(c4070h3);
                        if (La.n.j(c4070h3, c4070h.b(zC)) == La.l.f5423a) {
                            break;
                        }
                    }
                }
                if (c4070h2.w().size() == 1) {
                    List listW = c4070h2.w();
                    Intrinsics.checkNotNullExpressionValue(listW, "getValueParameters(...)");
                    InterfaceC3814i interfaceC3814iD = ((C4061Q) t.T0(listW)).getType().h0().d();
                    if (Intrinsics.areEqual(interfaceC3814iD != null ? Pa.e.h(interfaceC3814iD) : null, Pa.e.h(classDescriptor))) {
                    }
                }
                if (!ha.i.C(c4070h) && !C3731s.f33509f.contains(com.facebook.appevents.n.y(c4619iF, fc.a.f(c4070h, 3)))) {
                    arrayList.add(next);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(K9.q.k0(arrayList, 10));
        for (C4070h c4070h4 : arrayList) {
            C4070h c4070h5 = c4070h4;
            c4070h5.getClass();
            C4080r c4080rL0 = c4070h5.L0(Z.f8961b);
            c4080rL0.f35133b = classDescriptor;
            c4080rL0.y(classDescriptor.f());
            c4080rL0.f35144o = true;
            X xG = zC.g();
            if (xG == null) {
                C4080r.a(37);
                throw null;
            }
            c4080rL0.f35132a = xG;
            if (!C3731s.f33510g.contains(com.facebook.appevents.n.y(c4619iF, fc.a.f(c4070h4, 3)))) {
                c4080rL0.p((InterfaceC3861h) U8.b.v(this.f33496f, f33490h[2]));
            }
            AbstractC4081s abstractC4081sI0 = c4080rL0.f35153x.I0(c4080rL0);
            Intrinsics.checkNotNull(abstractC4081sI0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
            arrayList2.add((C4070h) abstractC4081sI0);
        }
        return arrayList2;
    }

    @Override // ma.InterfaceC3927b
    public final Collection c(InterfaceC3811f classDescriptor) {
        Set setA;
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        g().getClass();
        Set set = y.f4884a;
        C4619i c4619iF = f(classDescriptor);
        if (c4619iF != null && (setA = c4619iF.K().a()) != null) {
            set = setA;
        }
        return set;
    }

    @Override // ma.InterfaceC3929d
    public final boolean d(InterfaceC3811f classDescriptor, v functionDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        C4619i c4619iF = f(classDescriptor);
        if (c4619iF == null || !functionDescriptor.getAnnotations().f(ma.e.f34521a)) {
            return true;
        }
        g().getClass();
        String strF = fc.a.f(functionDescriptor, 3);
        C4624n c4624nK = c4619iF.K();
        Ia.f name = functionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Collection collectionB = c4624nK.b(name, EnumC4419c.f37287a);
        if (!(collectionB instanceof Collection) || !collectionB.isEmpty()) {
            Iterator it = collectionB.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(fc.a.f((C4054J) it.next(), 3), strF)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ma.InterfaceC3927b
    public final Collection e(InterfaceC3811f classDescriptor) {
        boolean zIsAssignableFrom = false;
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        Ia.e fqName = Pa.e.h(classDescriptor);
        LinkedHashSet linkedHashSet = C3731s.f33504a;
        boolean zA = C3731s.a(fqName);
        B b8 = this.f33493c;
        if (zA) {
            return K9.p.f0((B) U8.b.v(this.f33494d, f33490h[1]), b8);
        }
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (C3731s.a(fqName)) {
            zIsAssignableFrom = true;
        } else {
            String str = C3716d.f33449a;
            Ia.b bVarF = C3716d.f(fqName);
            if (bVarF != null) {
                try {
                    zIsAssignableFrom = Serializable.class.isAssignableFrom(Class.forName(bVarF.a().b()));
                } catch (ClassNotFoundException unused) {
                }
            }
        }
        return zIsAssignableFrom ? Yb.l.X(b8) : w.f4882a;
    }

    public final C4619i f(InterfaceC3811f interfaceC3811f) {
        Ia.c cVarA;
        if (interfaceC3811f == null) {
            ha.i.a(109);
            throw null;
        }
        if (ha.i.b(interfaceC3811f, ha.o.f32887a) || !ha.i.H(interfaceC3811f)) {
            return null;
        }
        Ia.e eVarH = Pa.e.h(interfaceC3811f);
        if (!eVarH.d()) {
            return null;
        }
        String str = C3716d.f33449a;
        Ia.b bVarF = C3716d.f(eVarH);
        if (bVarF == null || (cVarA = bVarF.a()) == null) {
            return null;
        }
        na.z zVar = g().f33473a;
        EnumC4419c enumC4419c = EnumC4419c.f37287a;
        InterfaceC3811f interfaceC3811fI0 = Yb.d.i0(zVar, cVarA);
        if (interfaceC3811fI0 instanceof C4619i) {
            return (C4619i) interfaceC3811fI0;
        }
        return null;
    }

    public final C3721i g() {
        return (C3721i) U8.b.v(this.f33492b, f33490h[0]);
    }
}
