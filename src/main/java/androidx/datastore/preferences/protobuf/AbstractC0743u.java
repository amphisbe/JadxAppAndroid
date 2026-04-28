package androidx.datastore.preferences.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0743u extends AbstractC0724a {
    private static Map<Object, AbstractC0743u> defaultInstanceMap = new ConcurrentHashMap();
    protected int memoizedSerializedSize;
    protected h0 unknownFields;

    public AbstractC0743u() {
        this.memoizedHashCode = 0;
        this.unknownFields = h0.f9815f;
        this.memoizedSerializedSize = -1;
    }

    public static AbstractC0743u e(Class cls) {
        AbstractC0743u abstractC0743u = defaultInstanceMap.get(cls);
        if (abstractC0743u == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0743u = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (abstractC0743u == null) {
            abstractC0743u = (AbstractC0743u) ((AbstractC0743u) q0.a(cls)).d(6);
            if (abstractC0743u == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, abstractC0743u);
        }
        return abstractC0743u;
    }

    public static Object f(Method method, AbstractC0724a abstractC0724a, Object... objArr) {
        try {
            return method.invoke(abstractC0724a, objArr);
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

    public static void h(Class cls, AbstractC0743u abstractC0743u) {
        defaultInstanceMap.put(cls, abstractC0743u);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0724a
    public final int a() {
        if (this.memoizedSerializedSize == -1) {
            X x3 = X.f9774c;
            x3.getClass();
            this.memoizedSerializedSize = x3.a(getClass()).b(this);
        }
        return this.memoizedSerializedSize;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0724a
    public final void c(C0732i c0732i) {
        X x3 = X.f9774c;
        x3.getClass();
        a0 a0VarA = x3.a(getClass());
        I i7 = c0732i.f9823c;
        if (i7 == null) {
            i7 = new I(c0732i);
        }
        a0VarA.a(this, i7);
    }

    public abstract Object d(int i7);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((AbstractC0743u) d(6)).getClass().isInstance(obj)) {
            return false;
        }
        X x3 = X.f9774c;
        x3.getClass();
        return x3.a(getClass()).d(this, (AbstractC0743u) obj);
    }

    public final boolean g() {
        byte bByteValue = ((Byte) d(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        X x3 = X.f9774c;
        x3.getClass();
        boolean zIsInitialized = x3.a(getClass()).isInitialized(this);
        d(2);
        return zIsInitialized;
    }

    public final int hashCode() {
        int i7 = this.memoizedHashCode;
        if (i7 != 0) {
            return i7;
        }
        X x3 = X.f9774c;
        x3.getClass();
        int iF = x3.a(getClass()).f(this);
        this.memoizedHashCode = iF;
        return iF;
    }

    public final String toString() {
        String string = super.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        P.l(this, sb2, 0);
        return sb2.toString();
    }
}
