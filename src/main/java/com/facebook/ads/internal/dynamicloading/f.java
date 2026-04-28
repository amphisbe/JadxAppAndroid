package com.facebook.ads.internal.dynamicloading;

import R1.q;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19491b;

    public /* synthetic */ f(Object obj, int i7) {
        this.f19490a = i7;
        this.f19491b = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        switch (this.f19490a) {
            case 0:
                if ("toString".equals(method.getName())) {
                    return null;
                }
                ((g) this.f19491b).f19492a = method;
                return null;
            default:
                try {
                    return Class.forName(method.getDeclaringClass().getName(), true, q.class.getClassLoader()).getDeclaredMethod(method.getName(), method.getParameterTypes()).invoke((q) this.f19491b, objArr);
                } catch (InvocationTargetException e2) {
                    throw e2.getTargetException();
                } catch (ReflectiveOperationException e10) {
                    throw new RuntimeException("Reflection failed for method " + method, e10);
                }
        }
    }
}
