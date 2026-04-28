package ea;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ka.InterfaceC3800O;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import qa.AbstractC4285c;

/* JADX INFO: loaded from: classes4.dex */
public abstract class G implements ClassBasedDeclarationContainer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mb.j f31485a = new mb.j("<v#(\\d+)>");

    public static void a(ArrayList arrayList, ArrayList arrayList2, boolean z3) {
        Class cls;
        cls = DefaultConstructorMarker.class;
        boolean zAreEqual = Intrinsics.areEqual(K9.t.M0(arrayList2), cls);
        List listSubList = arrayList2;
        if (zAreEqual) {
            listSubList = arrayList2.subList(0, arrayList2.size() - 1);
        }
        arrayList.addAll(listSubList);
        int size = (listSubList.size() + 31) / 32;
        for (int i7 = 0; i7 < size; i7++) {
            Class TYPE = Integer.TYPE;
            Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
            arrayList.add(TYPE);
        }
        cls = z3 ? DefaultConstructorMarker.class : Object.class;
        Intrinsics.checkNotNull(cls);
        arrayList.add(cls);
    }

    public static Method j(Class cls, String str, Class[] clsArr, Class cls2, boolean z3) {
        Class clsM;
        Method methodJ;
        if (z3) {
            clsArr[0] = cls;
        }
        Method methodN = n(cls, str, clsArr, cls2);
        if (methodN != null) {
            return methodN;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (methodJ = j(superclass, str, clsArr, cls2, z3)) != null) {
            return methodJ;
        }
        Iterator it = ArrayIteratorKt.iterator(cls.getInterfaces());
        while (it.hasNext()) {
            Class cls3 = (Class) it.next();
            Intrinsics.checkNotNull(cls3);
            Method methodJ2 = j(cls3, str, clsArr, cls2, z3);
            if (methodJ2 != null) {
                return methodJ2;
            }
            if (z3 && (clsM = y6.u0.M(AbstractC4285c.d(cls3), cls3.getName().concat("$DefaultImpls"))) != null) {
                clsArr[0] = cls3;
                Method methodN2 = n(clsM, str, clsArr, cls2);
                if (methodN2 != null) {
                    return methodN2;
                }
            }
        }
        return null;
    }

    public static Constructor m(Class cls, ArrayList arrayList) {
        try {
            Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static Method n(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (Intrinsics.areEqual(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (Intrinsics.areEqual(method.getName(), str) && Intrinsics.areEqual(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final Method b(String name, String desc, boolean z3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        if (Intrinsics.areEqual(name, "<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z3) {
            arrayList.add(getJClass());
        }
        androidx.viewpager.widget.b bVarK = k(desc, true);
        a(arrayList, (ArrayList) bVarK.f10326b, false);
        Class clsH = h();
        String strM = AbstractC3879d.m(name, "$default");
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class cls = (Class) bVarK.f10327c;
        Intrinsics.checkNotNull(cls);
        return j(clsH, strM, clsArr, cls, z3);
    }

    public final Method c(String name, String desc) {
        Method methodJ;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        if (Intrinsics.areEqual(name, "<init>")) {
            return null;
        }
        androidx.viewpager.widget.b bVarK = k(desc, true);
        Class[] clsArr = (Class[]) ((ArrayList) bVarK.f10326b).toArray(new Class[0]);
        Class cls = (Class) bVarK.f10327c;
        Intrinsics.checkNotNull(cls);
        Method methodJ2 = j(h(), name, clsArr, cls, false);
        if (methodJ2 != null) {
            return methodJ2;
        }
        if (!h().isInterface() || (methodJ = j(Object.class, name, clsArr, cls, false)) == null) {
            return null;
        }
        return methodJ;
    }

    public abstract Collection d();

    public abstract Collection e(Ia.f fVar);

    public abstract InterfaceC3800O f(int i7);

    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Collection g(Sa.o r9, ea.E r10) {
        /*
            r8 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "belonginess"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            ea.F r0 = new ea.F
            r0.<init>(r8)
            r1 = 0
            r2 = 3
            java.util.Collection r9 = a5.AbstractC0702b.r(r9, r1, r2)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r9 = r9.iterator()
        L20:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto L6b
            java.lang.Object r3 = r9.next()
            ka.l r3 = (ka.InterfaceC3817l) r3
            boolean r4 = r3 instanceof ka.InterfaceC3809d
            if (r4 == 0) goto L64
            r4 = r3
            ka.d r4 = (ka.InterfaceC3809d) r4
            ka.p r5 = r4.getVisibility()
            ka.p r6 = ka.AbstractC3822q.f34024h
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 != 0) goto L64
            java.lang.String r5 = "member"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
            ka.c r4 = r4.getKind()
            r4.getClass()
            ka.c r5 = ka.EnumC3808c.f33991b
            r6 = 0
            r7 = 1
            if (r4 == r5) goto L53
            r4 = r7
            goto L54
        L53:
            r4 = r6
        L54:
            ea.E r5 = ea.E.f31482a
            if (r10 != r5) goto L59
            r6 = r7
        L59:
            if (r4 != r6) goto L64
            J9.A r4 = J9.A.f4453a
            java.lang.Object r3 = r3.J(r0, r4)
            ea.r r3 = (ea.r) r3
            goto L65
        L64:
            r3 = r1
        L65:
            if (r3 == 0) goto L20
            r2.add(r3)
            goto L20
        L6b:
            java.util.List r9 = K9.t.c1(r2)
            java.util.Collection r9 = (java.util.Collection) r9
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ea.G.g(Sa.o, ea.E):java.util.Collection");
    }

    public Class h() {
        Class<?> jClass = getJClass();
        List list = AbstractC4285c.f36411a;
        Intrinsics.checkNotNullParameter(jClass, "<this>");
        Class cls = (Class) AbstractC4285c.f36413c.get(jClass);
        return cls == null ? getJClass() : cls;
    }

    public abstract Collection i(Ia.f fVar);

    public final androidx.viewpager.widget.b k(String str, boolean z3) {
        int iO;
        ArrayList arrayList = new ArrayList();
        int i7 = 1;
        while (str.charAt(i7) != ')') {
            int i9 = i7;
            while (str.charAt(i9) == '[') {
                i9++;
            }
            char cCharAt = str.charAt(i9);
            if (mb.u.G("VZCBSIFJD", cCharAt)) {
                iO = i9 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new V9.a("Unknown type prefix in the method signature: ".concat(str));
                }
                iO = mb.u.O(str, ';', i7, false, 4) + 1;
            }
            arrayList.add(l(i7, iO, str));
            i7 = iO;
        }
        return new androidx.viewpager.widget.b(z3 ? l(i7 + 1, str.length(), str) : null, arrayList);
    }

    public final Class l(int i7, int i9, String str) throws ClassNotFoundException {
        char cCharAt = str.charAt(i7);
        if (cCharAt == 'L') {
            ClassLoader classLoaderD = AbstractC4285c.d(getJClass());
            String strSubstring = str.substring(i7 + 1, i9 - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderD.loadClass(mb.u.Z(strSubstring, '/', '.'));
            Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == '[') {
            Class clsL = l(i7 + 1, i9, str);
            Ia.c cVar = B0.f31476a;
            Intrinsics.checkNotNullParameter(clsL, "<this>");
            return Array.newInstance((Class<?>) clsL, 0).getClass();
        }
        if (cCharAt == 'V') {
            Class TYPE = Void.TYPE;
            Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == 'C') {
            return Character.TYPE;
        }
        if (cCharAt == 'B') {
            return Byte.TYPE;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'D') {
            return Double.TYPE;
        }
        throw new V9.a("Unknown type prefix in the method signature: ".concat(str));
    }
}
