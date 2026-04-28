package Ja;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: Ja.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0506m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0504k f4559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0507n f4561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0505l f4562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f4563e;

    public C0506m(AbstractC0504k abstractC0504k, Object obj, AbstractC0507n abstractC0507n, C0505l c0505l, Class cls) {
        if (abstractC0504k == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
        if (c0505l.f4557b == O.f4522f && abstractC0507n == null) {
            throw new IllegalArgumentException("Null messageDefaultInstance");
        }
        this.f4559a = abstractC0504k;
        this.f4560b = obj;
        this.f4561c = abstractC0507n;
        this.f4562d = c0505l;
        if (!InterfaceC0508o.class.isAssignableFrom(cls)) {
            this.f4563e = null;
            return;
        }
        try {
            this.f4563e = cls.getMethod("valueOf", Integer.TYPE);
        } catch (NoSuchMethodException e2) {
            String name = cls.getName();
            throw new RuntimeException(Z1.a.m(new StringBuilder(name.length() + 52), "Generated message class \"", name, "\" missing method \"valueOf\"."), e2);
        }
    }

    public final Object a(Object obj) {
        if (this.f4562d.f4557b.f4525a != P.ENUM) {
            return obj;
        }
        try {
            return this.f4563e.invoke(null, (Integer) obj);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public final Object b(Object obj) {
        return this.f4562d.f4557b.f4525a == P.ENUM ? Integer.valueOf(((InterfaceC0508o) obj).getNumber()) : obj;
    }
}
