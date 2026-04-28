package qa;

import Za.J;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4751d;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f36438a;

    public z(Object recordComponent) {
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        this.f36438a = recordComponent;
    }

    @Override // qa.v
    public final Member b() throws IllegalAccessException, InvocationTargetException {
        Object recordComponent = this.f36438a;
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        J j = P4.f.f6350b;
        Method method = null;
        if (j == null) {
            Class<?> cls = recordComponent.getClass();
            try {
                j = new J(14, (Object) cls.getMethod("getType", null), (Object) cls.getMethod("getAccessor", null), false);
            } catch (NoSuchMethodException unused) {
                j = new J(14, (Object) method, (Object) method, false);
            }
            P4.f.f6350b = j;
        }
        Method method2 = (Method) j.f8937c;
        if (method2 != null) {
            Object objInvoke = method2.invoke(recordComponent, null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
            method = (Method) objInvoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    public final InterfaceC4751d f() throws IllegalAccessException, InvocationTargetException {
        Object recordComponent = this.f36438a;
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        J j = P4.f.f6350b;
        Class cls = null;
        if (j == null) {
            Class<?> cls2 = recordComponent.getClass();
            try {
                j = new J(14, (Object) cls2.getMethod("getType", null), (Object) cls2.getMethod("getAccessor", null), false);
            } catch (NoSuchMethodException unused) {
                j = new J(14, (Object) cls, (Object) cls, false);
            }
            P4.f.f6350b = j;
        }
        Method method = (Method) j.f8936b;
        if (method != null) {
            Object objInvoke = method.invoke(recordComponent, null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
            cls = (Class) objInvoke;
        }
        if (cls != null) {
            return new p(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
