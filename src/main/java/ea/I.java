package ea;

import Za.AbstractC0685y;
import ba.InterfaceC1002g;
import fa.C3488h;
import fa.InterfaceC3487g;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k6.AbstractC3777b;
import ka.AbstractC3822q;
import ka.InterfaceC3811f;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import na.AbstractC4074l;
import na.C4061Q;
import na.C4070h;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
public final class I extends r implements FunctionBase, InterfaceC1002g, W9.a, W9.l, W9.b, W9.c, W9.d, W9.e, W9.f, W9.g, W9.h, W9.i, W9.j, W9.k, W9.p, W9.m, W9.n, W9.o, W9.q, W9.r, W9.s, W9.t, W9.u, W9.v, W9.w {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f31488m = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(I.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G f31489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f31490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f31491i;
    public final v0 j;
    public final Object k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f31492l;

    public I(G g10, String str, String str2, InterfaceC3827v interfaceC3827v, Object obj) {
        this.f31489g = g10;
        this.f31490h = str2;
        this.f31491i = obj;
        this.j = com.bumptech.glide.c.r(interfaceC3827v, new Va.A(4, this, str));
        J9.h hVar = J9.h.f4468b;
        this.k = C8.a.k(hVar, new H(this, 0));
        this.f31492l = C8.a.k(hVar, new H(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ea.r
    public final InterfaceC3487g c() {
        return (InterfaceC3487g) this.k.getValue();
    }

    @Override // ea.r
    public final G d() {
        return this.f31489g;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ea.r
    public final InterfaceC3487g e() {
        return (InterfaceC3487g) this.f31492l.getValue();
    }

    public final boolean equals(Object obj) {
        I iB = B0.b(obj);
        return iB != null && Intrinsics.areEqual(this.f31489g, iB.f31489g) && Intrinsics.areEqual(getName(), iB.getName()) && Intrinsics.areEqual(this.f31490h, iB.f31490h) && Intrinsics.areEqual(this.f31491i, iB.f31491i);
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public final int getArity() {
        return AbstractC3777b.m(c());
    }

    @Override // ba.InterfaceC0998c
    public final String getName() {
        String strB = ((AbstractC4074l) f()).getName().b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        return strB;
    }

    public final int hashCode() {
        return this.f31490h.hashCode() + ((getName().hashCode() + (this.f31489g.hashCode() * 31)) * 31);
    }

    @Override // ea.r
    public final boolean i() {
        return this.f31491i != CallableReference.NO_RECEIVER;
    }

    @Override // W9.a
    public final Object invoke() {
        return call(new Object[0]);
    }

    @Override // ba.InterfaceC1002g
    public final boolean isExternal() {
        return f().isExternal();
    }

    @Override // ba.InterfaceC1002g
    public final boolean isInfix() {
        return f().isInfix();
    }

    @Override // ba.InterfaceC1002g
    public final boolean isInline() {
        return f().isInline();
    }

    @Override // ba.InterfaceC1002g
    public final boolean isOperator() {
        return f().isOperator();
    }

    @Override // ba.InterfaceC0998c
    public final boolean isSuspend() {
        return f().isSuspend();
    }

    public final fa.x j(Constructor constructor, InterfaceC3827v descriptor, boolean z3) {
        Object obj = this.f31491i;
        Class cls = null;
        if (!z3) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            C4070h c4070h = descriptor instanceof C4070h ? (C4070h) descriptor : null;
            if (c4070h != null) {
                C4070h c4070h2 = c4070h;
                if (!AbstractC3822q.e(c4070h2.getVisibility())) {
                    InterfaceC3811f interfaceC3811fR = c4070h.R();
                    Intrinsics.checkNotNullExpressionValue(interfaceC3811fR, "getConstructedClass(...)");
                    if (!La.i.f(interfaceC3811fR) && !La.e.q(c4070h.R())) {
                        List listW = c4070h2.w();
                        Intrinsics.checkNotNullExpressionValue(listW, "getValueParameters(...)");
                        List list = listW;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                AbstractC0685y type = ((C4061Q) it.next()).getType();
                                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                                if (fc.a.x(type)) {
                                    if (i()) {
                                        return new C3488h(constructor, AbstractC4550a.f(obj, f()), 0);
                                    }
                                    Intrinsics.checkNotNullParameter(constructor, "constructor");
                                    Class declaringClass = constructor.getDeclaringClass();
                                    Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
                                    Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                                    Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
                                    return new fa.i(constructor, declaringClass, cls, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : Yb.d.N(genericParameterTypes, 0, genericParameterTypes.length - 1)), 0);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (i()) {
            return new C3488h(constructor, AbstractC4550a.f(obj, f()), 1);
        }
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Class declaringClass2 = constructor.getDeclaringClass();
        Intrinsics.checkNotNullExpressionValue(declaringClass2, "getDeclaringClass(...)");
        Class declaringClass3 = constructor.getDeclaringClass();
        Class<?> declaringClass4 = declaringClass3.getDeclaringClass();
        Class<?> cls2 = (declaringClass4 == null || Modifier.isStatic(declaringClass3.getModifiers())) ? null : declaringClass4;
        Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
        Intrinsics.checkNotNullExpressionValue(genericParameterTypes2, "getGenericParameterTypes(...)");
        return new fa.i(constructor, declaringClass2, cls2, genericParameterTypes2, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final fa.w k(java.lang.reflect.Method r6) {
        /*
            r5 = this;
            boolean r0 = r5.i()
            if (r0 == 0) goto L43
            fa.t r0 = new fa.t
            ka.v r1 = r5.f()
            na.t r1 = r1.z()
            java.lang.Object r2 = r5.f31491i
            if (r1 == 0) goto L37
            Za.y r1 = r1.getType()
            boolean r1 = La.i.c(r1)
            r3 = 1
            if (r1 != r3) goto L37
            java.lang.Class[] r1 = r6.getParameterTypes()
            java.lang.String r4 = "getParameterTypes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.lang.Object r1 = K9.AbstractC0528l.u0(r1)
            java.lang.Class r1 = (java.lang.Class) r1
            if (r1 == 0) goto L37
            boolean r1 = r1.isInterface()
            if (r1 != r3) goto L37
            goto L3f
        L37:
            ka.v r1 = r5.f()
            java.lang.Object r2 = w2.AbstractC4550a.f(r2, r1)
        L3f:
            r0.<init>(r6, r2)
            goto L49
        L43:
            fa.v r0 = new fa.v
            r1 = 2
            r0.<init>(r6, r1)
        L49:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ea.I.k(java.lang.reflect.Method):fa.w");
    }

    @Override // ea.r
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final InterfaceC3827v f() {
        ba.z zVar = f31488m[0];
        Object objInvoke = this.j.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return (InterfaceC3827v) objInvoke;
    }

    public final String toString() {
        Ka.i iVar = y0.f31636a;
        return y0.b(f());
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        return call(obj);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return call(obj, obj2);
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return call(obj, obj2, obj3);
    }

    @Override // W9.t
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return call(obj, obj2, obj3, obj4, obj5, obj6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public I(G container, InterfaceC3827v descriptor) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String strB = ((AbstractC4074l) descriptor).getName().b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        this(container, strB, z0.c(descriptor).e(), descriptor, CallableReference.NO_RECEIVER);
    }
}
