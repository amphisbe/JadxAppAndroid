package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Unsafe f9845a;

    public p0(Unsafe unsafe) {
        this.f9845a = unsafe;
    }

    public final int a(Class cls) {
        return this.f9845a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f9845a.arrayIndexScale(cls);
    }

    public abstract boolean c(Object obj, long j);

    public abstract byte d(Object obj, long j);

    public abstract double e(Object obj, long j);

    public abstract float f(Object obj, long j);

    public final int g(Object obj, long j) {
        return this.f9845a.getInt(obj, j);
    }

    public final long h(Object obj, long j) {
        return this.f9845a.getLong(obj, j);
    }

    public final Object i(Object obj, long j) {
        return this.f9845a.getObject(obj, j);
    }

    public final long j(Field field) {
        return this.f9845a.objectFieldOffset(field);
    }

    public abstract void k(Object obj, long j, boolean z3);

    public abstract void l(Object obj, long j, byte b8);

    public abstract void m(Object obj, long j, double d9);

    public abstract void n(Object obj, long j, float f5);

    public final void o(Object obj, long j, int i7) {
        this.f9845a.putInt(obj, j, i7);
    }

    public final void p(Object obj, long j, long j9) {
        this.f9845a.putLong(obj, j, j9);
    }

    public final void q(Object obj, long j, Object obj2) {
        this.f9845a.putObject(obj, j, obj2);
    }
}
