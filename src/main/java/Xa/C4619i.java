package xa;

import K9.AbstractC0528l;
import Za.P;
import Za.a0;
import ab.C0716f;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ka.AbstractC3822q;
import ka.C3801P;
import ka.C3804T;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3812g;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import ka.X;
import ka.e0;
import ka.h0;
import ka.k0;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;
import na.AbstractC4071i;
import na.C4070h;
import oa.C4128a;
import oa.C4129b;
import oa.C4130c;
import va.InterfaceC4536c;
import wa.C4568a;
import wa.C4570c;
import ya.C4724a;

/* JADX INFO: renamed from: xa.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4619i extends AbstractC4071i implements InterfaceC4536c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final A5.e f38810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qa.n f38811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC3811f f38812i;
    public final A5.e j;
    public final J9.n k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final EnumC3812g f38813l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final EnumC3786A f38814m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k0 f38815n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f38816o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Xa.i f38817p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C4624n f38818q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C3801P f38819r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Sa.i f38820s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C4608C f38821t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C4570c f38822u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Ya.i f38823v;

    static {
        String[] elements = {"equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString"};
        Intrinsics.checkNotNullParameter(elements, "elements");
        AbstractC0528l.H0(elements);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4619i(A5.e outerContext, InterfaceC3817l containingDeclaration, qa.n jClass, InterfaceC3811f interfaceC3811f) throws IllegalAccessException, InvocationTargetException {
        EnumC3786A enumC3786AA;
        super(((C4568a) outerContext.f190b).f38600a, containingDeclaration, jClass.e(), ((C4568a) outerContext.f190b).j.a(jClass));
        Intrinsics.checkNotNullParameter(outerContext, "outerContext");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.f38810g = outerContext;
        this.f38811h = jClass;
        this.f38812i = interfaceC3811f;
        A5.e eVarB = com.facebook.appevents.g.b(outerContext, this, jClass, 4);
        this.j = eVarB;
        C4568a c4568a = (C4568a) eVarB.f190b;
        c4568a.f38606g.getClass();
        this.k = C8.a.l(new C4617g(this, 0));
        Class cls = jClass.f36427a;
        this.f38813l = cls.isAnnotation() ? EnumC3812g.f34006e : cls.isInterface() ? EnumC3812g.f34003b : cls.isEnum() ? EnumC3812g.f34004c : EnumC3812g.f34002a;
        if (cls.isAnnotation() || cls.isEnum()) {
            enumC3786AA = EnumC3786A.f33962b;
        } else {
            C3804T c3804t = EnumC3786A.f33961a;
            boolean zH = jClass.h();
            boolean z3 = jClass.h() || Modifier.isAbstract(cls.getModifiers()) || cls.isInterface();
            boolean z7 = !Modifier.isFinal(cls.getModifiers());
            c3804t.getClass();
            enumC3786AA = C3804T.a(zH, z3, z7);
        }
        this.f38814m = enumC3786AA;
        int modifiers = cls.getModifiers();
        this.f38815n = Modifier.isPublic(modifiers) ? h0.f34010c : Modifier.isPrivate(modifiers) ? e0.f34000c : Modifier.isProtected(modifiers) ? Modifier.isStatic(modifiers) ? C4130c.f35549c : C4129b.f35548c : C4128a.f35547c;
        Class<?> declaringClass = cls.getDeclaringClass();
        this.f38816o = ((declaringClass != null ? new qa.n(declaringClass) : null) == null || Modifier.isStatic(cls.getModifiers())) ? false : true;
        this.f38817p = new Xa.i(this);
        C4624n c4624n = new C4624n(eVarB, this, jClass, interfaceC3811f != null, null);
        this.f38818q = c4624n;
        C3804T c3804t2 = C3801P.f33979d;
        Ya.l storageManager = c4568a.f38600a;
        c4568a.f38618u.getClass();
        Aa.b scopeFactory = new Aa.b(this, 28);
        c3804t2.getClass();
        C0716f kotlinTypeRefinerForOwnerModule = C0716f.f9138a;
        Intrinsics.checkNotNullParameter(this, "classDescriptor");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
        Intrinsics.checkNotNullParameter(scopeFactory, "scopeFactory");
        this.f38819r = new C3801P(this, storageManager, scopeFactory);
        this.f38820s = new Sa.i(c4624n);
        this.f38821t = new C4608C(eVarB, jClass, this);
        this.f38822u = com.facebook.appevents.i.u(eVarB, jClass);
        C4617g c4617g = new C4617g(this, 1);
        storageManager.getClass();
        this.f38823v = new Ya.i(storageManager, c4617g);
    }

    @Override // na.AbstractC4064b, ka.InterfaceC3811f
    public final Sa.o H() {
        return this.f38820s;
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
    public final Sa.o X() {
        return this.f38821t;
    }

    @Override // ka.InterfaceC3811f
    public final InterfaceC3811f Y() {
        return null;
    }

    @Override // na.AbstractC4064b, ka.InterfaceC3811f
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final C4624n K() {
        Sa.o oVarK = super.K();
        Intrinsics.checkNotNull(oVarK, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
        return (C4624n) oVarK;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3815j
    public final List g() {
        return (List) this.f38823v.invoke();
    }

    @Override // la.InterfaceC3854a
    public final InterfaceC3861h getAnnotations() {
        return this.f38822u;
    }

    @Override // ka.InterfaceC3811f
    public final EnumC3812g getKind() {
        return this.f38813l;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z, ka.InterfaceC3820o
    public final C3821p getVisibility() {
        C3821p c3821p = AbstractC3822q.f34017a;
        k0 k0Var = this.f38815n;
        if (Intrinsics.areEqual(k0Var, c3821p)) {
            Class<?> declaringClass = this.f38811h.f36427a.getDeclaringClass();
            if ((declaringClass != null ? new qa.n(declaringClass) : null) == null) {
                C3821p c3821p2 = ta.p.f37587a;
                Intrinsics.checkNotNull(c3821p2);
                return c3821p2;
            }
        }
        return J4.i.y(k0Var);
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z
    public final EnumC3786A h() {
        return this.f38814m;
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
        return (C4624n) this.f38819r.a(kotlinTypeRefiner);
    }

    @Override // ka.InterfaceC3814i
    public final P l() {
        return this.f38817p;
    }

    @Override // ka.InterfaceC3811f
    public final Collection m() {
        return (List) this.f38818q.f38841q.invoke();
    }

    @Override // ka.InterfaceC3811f
    public final Collection p() throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        lb.i iVarU0;
        if (this.f38814m != EnumC3786A.f33963c) {
            return K9.w.f4882a;
        }
        Object obj = null;
        C4724a c4724aX = J4.i.x(a0.f8966b, false, false, null, 7);
        Class clazz = this.f38811h.f36427a;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Y1.h hVar = T8.a.f7604c;
        if (hVar == null) {
            try {
                hVar = new Y1.h(23, Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
            } catch (NoSuchMethodException unused) {
                hVar = new Y1.h(23, obj, obj, obj, obj);
            }
            T8.a.f7604c = hVar;
        }
        Method method = (Method) hVar.f8619c;
        if (method == null) {
            clsArr = null;
        } else {
            Object objInvoke = method.invoke(clazz, null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
            clsArr = (Class[]) objInvoke;
        }
        if (clsArr != null) {
            ArrayList arrayList = new ArrayList(clsArr.length);
            for (Class cls : clsArr) {
                arrayList.add(new qa.p(cls));
            }
            iVarU0 = K9.t.u0(arrayList);
        } else {
            iVarU0 = lb.d.f34231a;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = iVarU0.iterator();
        while (it.hasNext()) {
            InterfaceC3814i interfaceC3814iD = ((a2.f) this.j.f194f).G((qa.p) it.next(), c4724aX).h0().d();
            InterfaceC3811f interfaceC3811f = interfaceC3814iD instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3814iD : null;
            if (interfaceC3811f != null) {
                arrayList2.add(interfaceC3811f);
            }
        }
        return K9.t.Y0(new C4618h(), arrayList2);
    }

    @Override // ka.InterfaceC3815j
    public final boolean q() {
        return this.f38816o;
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
        return "Lazy Java class " + Pa.e.h(this);
    }
}
