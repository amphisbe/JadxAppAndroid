package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f9846a = Logger.getLogger(q0.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Unsafe f9847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p0 f9848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f9849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f9850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f9851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f9852g;

    static {
        Class<?> cls;
        boolean z3;
        p0 p0Var;
        boolean z7 = false;
        Unsafe unsafeL = l();
        f9847b = unsafeL;
        Class cls2 = AbstractC0726c.f9789a;
        Class cls3 = Long.TYPE;
        boolean zE = e(cls3);
        Class cls4 = Integer.TYPE;
        boolean zE2 = e(cls4);
        p0 o0Var = null;
        if (unsafeL != null) {
            if (!AbstractC0726c.a()) {
                o0Var = new o0(unsafeL);
            } else if (zE) {
                o0Var = new n0(unsafeL, 1);
            } else if (zE2) {
                o0Var = new n0(unsafeL, 0);
            }
        }
        f9848c = o0Var;
        if (unsafeL != null) {
            try {
                cls = unsafeL.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, cls3);
            } catch (Throwable th) {
                f9846a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
            }
            if (d() == null) {
                z7 = false;
            } else {
                if (!AbstractC0726c.a()) {
                    cls.getMethod("getByte", cls3);
                    cls.getMethod("putByte", cls3, Byte.TYPE);
                    cls.getMethod("getInt", cls3);
                    cls.getMethod("putInt", cls3, cls4);
                    cls.getMethod("getLong", cls3);
                    cls.getMethod("putLong", cls3, cls3);
                    cls.getMethod("copyMemory", cls3, cls3, cls3);
                    cls.getMethod("copyMemory", Object.class, cls3, Object.class, cls3, cls3);
                }
                z7 = true;
            }
        }
        f9849d = z7;
        Unsafe unsafe = f9847b;
        if (unsafe == null) {
            z3 = false;
        } else {
            try {
                Class<?> cls5 = unsafe.getClass();
                cls5.getMethod("objectFieldOffset", Field.class);
                cls5.getMethod("arrayBaseOffset", Class.class);
                cls5.getMethod("arrayIndexScale", Class.class);
                Class cls6 = Long.TYPE;
                cls5.getMethod("getInt", Object.class, cls6);
                cls5.getMethod("putInt", Object.class, cls6, Integer.TYPE);
                cls5.getMethod("getLong", Object.class, cls6);
                cls5.getMethod("putLong", Object.class, cls6, cls6);
                cls5.getMethod("getObject", Object.class, cls6);
                cls5.getMethod("putObject", Object.class, cls6, Object.class);
                if (!AbstractC0726c.a()) {
                    cls5.getMethod("getByte", Object.class, cls6);
                    cls5.getMethod("putByte", Object.class, cls6, Byte.TYPE);
                    cls5.getMethod("getBoolean", Object.class, cls6);
                    cls5.getMethod("putBoolean", Object.class, cls6, Boolean.TYPE);
                    cls5.getMethod("getFloat", Object.class, cls6);
                    cls5.getMethod("putFloat", Object.class, cls6, Float.TYPE);
                    cls5.getMethod("getDouble", Object.class, cls6);
                    cls5.getMethod("putDouble", Object.class, cls6, Double.TYPE);
                }
                z3 = true;
            } catch (Throwable th2) {
                f9846a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
                z3 = false;
            }
        }
        f9850e = z3;
        f9851f = b(byte[].class);
        b(boolean[].class);
        c(boolean[].class);
        b(int[].class);
        c(int[].class);
        b(long[].class);
        c(long[].class);
        b(float[].class);
        c(float[].class);
        b(double[].class);
        c(double[].class);
        b(Object[].class);
        c(Object[].class);
        Field fieldD = d();
        if (fieldD != null && (p0Var = f9848c) != null) {
            p0Var.j(fieldD);
        }
        f9852g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static Object a(Class cls) {
        try {
            return f9847b.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static int b(Class cls) {
        if (f9850e) {
            return f9848c.a(cls);
        }
        return -1;
    }

    public static void c(Class cls) {
        if (f9850e) {
            f9848c.b(cls);
        }
    }

    public static Field d() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC0726c.a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    public static boolean e(Class cls) {
        if (!AbstractC0726c.a()) {
            return false;
        }
        try {
            Class cls2 = AbstractC0726c.f9789a;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static byte f(byte[] bArr, long j) {
        return f9848c.d(bArr, f9851f + j);
    }

    public static byte g(Object obj, long j) {
        return (byte) ((f9848c.g(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    public static byte h(Object obj, long j) {
        return (byte) ((f9848c.g(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255);
    }

    public static int i(AbstractC0724a abstractC0724a, long j) {
        return f9848c.g(abstractC0724a, j);
    }

    public static long j(AbstractC0724a abstractC0724a, long j) {
        return f9848c.h(abstractC0724a, j);
    }

    public static Object k(Object obj, long j) {
        return f9848c.i(obj, j);
    }

    public static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new m0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void m(byte[] bArr, long j, byte b8) {
        f9848c.l(bArr, f9851f + j, b8);
    }

    public static void n(Object obj, long j, byte b8) {
        long j9 = (-4) & j;
        int iG = f9848c.g(obj, j9);
        int i7 = ((~((int) j)) & 3) << 3;
        p(obj, j9, ((255 & b8) << i7) | (iG & (~(255 << i7))));
    }

    public static void o(Object obj, long j, byte b8) {
        long j9 = (-4) & j;
        int i7 = (((int) j) & 3) << 3;
        p(obj, j9, ((255 & b8) << i7) | (f9848c.g(obj, j9) & (~(255 << i7))));
    }

    public static void p(Object obj, long j, int i7) {
        f9848c.o(obj, j, i7);
    }

    public static void q(Object obj, long j, long j9) {
        f9848c.p(obj, j, j9);
    }

    public static void r(Object obj, long j, Object obj2) {
        f9848c.q(obj, j, obj2);
    }
}
