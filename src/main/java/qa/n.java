package qa;

import K9.AbstractC0528l;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4749b;
import za.InterfaceC4752e;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends r implements InterfaceC4749b, InterfaceC4752e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f36427a;

    public n(Class klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f36427a = klass;
    }

    @Override // za.InterfaceC4749b
    public final C4286d a(Ia.c fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Class cls = this.f36427a;
        if (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) {
            return null;
        }
        return U8.b.p(declaredAnnotations, fqName);
    }

    public final Collection b() {
        Field[] declaredFields = this.f36427a.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        return lb.k.Z(lb.k.V(lb.k.O(AbstractC0528l.n0(declaredFields), k.f36424a), l.f36425a));
    }

    public final Ia.c c() {
        return AbstractC4285c.a(this.f36427a).a();
    }

    public final Collection d() {
        Method[] declaredMethods = this.f36427a.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        return lb.k.Z(lb.k.V(lb.k.N(AbstractC0528l.n0(declaredMethods), new Aa.b(this, 20)), m.f36426a));
    }

    public final Ia.f e() {
        Class cls = this.f36427a;
        if (!cls.isAnonymousClass()) {
            Ia.f fVarE = Ia.f.e(cls.getSimpleName());
            Intrinsics.checkNotNull(fVarE);
            return fVarE;
        }
        String name = cls.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Ia.f fVarE2 = Ia.f.e(mb.u.l0(name, "."));
        Intrinsics.checkNotNull(fVarE2);
        return fVarE2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            if (Intrinsics.areEqual(this.f36427a, ((n) obj).f36427a)) {
                return true;
            }
        }
        return false;
    }

    public final ArrayList f() {
        Class clazz = this.f36427a;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Y1.h hVar = T8.a.f7604c;
        if (hVar == null) {
            try {
                hVar = new Y1.h(23, Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
            } catch (NoSuchMethodException unused) {
                hVar = new Y1.h(23, objArr, objArr, objArr, objArr);
            }
            T8.a.f7604c = hVar;
        }
        Method method = (Method) hVar.f8621e;
        objArr = method != null ? (Object[]) method.invoke(clazz, null) : null;
        if (objArr == null) {
            objArr = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(new z(obj));
        }
        return arrayList;
    }

    public final boolean g() throws IllegalAccessException, InvocationTargetException {
        Class clazz = this.f36427a;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Y1.h hVar = T8.a.f7604c;
        Boolean bool = null;
        if (hVar == null) {
            try {
                hVar = new Y1.h(23, Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
            } catch (NoSuchMethodException unused) {
                hVar = new Y1.h(23, bool, bool, bool, bool);
            }
            T8.a.f7604c = hVar;
        }
        Method method = (Method) hVar.f8620d;
        if (method != null) {
            Object objInvoke = method.invoke(clazz, null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // za.InterfaceC4749b
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        Class cls = this.f36427a;
        return (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) ? K9.w.f4882a : U8.b.r(declaredAnnotations);
    }

    @Override // za.InterfaceC4752e
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.f36427a.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new C4280B(typeVariable));
        }
        return arrayList;
    }

    public final boolean h() throws IllegalAccessException, InvocationTargetException {
        Class clazz = this.f36427a;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Y1.h hVar = T8.a.f7604c;
        Boolean bool = null;
        if (hVar == null) {
            try {
                hVar = new Y1.h(23, Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
            } catch (NoSuchMethodException unused) {
                hVar = new Y1.h(23, bool, bool, bool, bool);
            }
            T8.a.f7604c = hVar;
        }
        Method method = (Method) hVar.f8618b;
        if (method != null) {
            Object objInvoke = method.invoke(clazz, null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final int hashCode() {
        return this.f36427a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        Z1.a.x(n.class, sb2, ": ");
        sb2.append(this.f36427a);
        return sb2.toString();
    }
}
