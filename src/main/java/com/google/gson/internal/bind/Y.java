package com.google.gson.internal.bind;

import f7.C3471a;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Y {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final com.google.gson.I f20549A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final com.google.gson.I f20550B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.gson.I f20551a = new TypeAdapters$31(Class.class, new D().nullSafe());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.I f20552b = new TypeAdapters$31(BitSet.class, new N().nullSafe());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Q f20553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.gson.I f20554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.gson.I f20555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.gson.I f20556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.gson.I f20557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.gson.I f20558h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.gson.I f20559i;
    public static final com.google.gson.I j;
    public static final C3051u k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.google.gson.I f20560l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final z f20561m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final A f20562n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final B f20563o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.google.gson.I f20564p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final com.google.gson.I f20565q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final com.google.gson.I f20566r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.google.gson.I f20567s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final com.google.gson.I f20568t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final com.google.gson.I f20569u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final com.google.gson.I f20570v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final com.google.gson.I f20571w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final com.google.gson.I f20572x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final com.google.gson.I f20573y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final M f20574z;

    static {
        P p7 = new P();
        f20553c = new Q();
        f20554d = new TypeAdapters$32(Boolean.TYPE, Boolean.class, p7);
        f20555e = new TypeAdapters$32(Byte.TYPE, Byte.class, new S());
        f20556f = new TypeAdapters$32(Short.TYPE, Short.class, new T());
        f20557g = new TypeAdapters$32(Integer.TYPE, Integer.class, new U());
        f20558h = new TypeAdapters$31(AtomicInteger.class, new V().nullSafe());
        f20559i = new TypeAdapters$31(AtomicBoolean.class, new W().nullSafe());
        j = new TypeAdapters$31(AtomicIntegerArray.class, new C3050t().nullSafe());
        k = new C3051u();
        new C3052v();
        new C3053w();
        f20560l = new TypeAdapters$32(Character.TYPE, Character.class, new C3054x());
        C3055y c3055y = new C3055y();
        f20561m = new z();
        f20562n = new A();
        f20563o = new B();
        f20564p = new TypeAdapters$31(String.class, c3055y);
        f20565q = new TypeAdapters$31(StringBuilder.class, new C());
        f20566r = new TypeAdapters$31(StringBuffer.class, new E());
        f20567s = new TypeAdapters$31(URL.class, new F());
        f20568t = new TypeAdapters$31(URI.class, new G());
        f20569u = new TypeAdapters$34(InetAddress.class, new H());
        f20570v = new TypeAdapters$31(UUID.class, new I());
        f20571w = new TypeAdapters$31(Currency.class, new J().nullSafe());
        final K k9 = new K();
        f20572x = new com.google.gson.I() { // from class: com.google.gson.internal.bind.TypeAdapters$33
            @Override // com.google.gson.I
            public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a) {
                Class cls = c3471a.f31913a;
                if (cls == Calendar.class || cls == GregorianCalendar.class) {
                    return k9;
                }
                return null;
            }

            public final String toString() {
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + k9 + "]";
            }
        };
        f20573y = new TypeAdapters$31(Locale.class, new L());
        M m3 = new M();
        f20574z = m3;
        f20549A = new TypeAdapters$34(com.google.gson.s.class, m3);
        f20550B = new com.google.gson.I() { // from class: com.google.gson.internal.bind.TypeAdapters$29
            @Override // com.google.gson.I
            public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a) {
                Class superclass = c3471a.f31913a;
                if (!Enum.class.isAssignableFrom(superclass) || superclass == Enum.class) {
                    return null;
                }
                if (!superclass.isEnum()) {
                    superclass = superclass.getSuperclass();
                }
                return new C3049s(superclass);
            }
        };
    }

    public static com.google.gson.I a(final C3471a c3471a, final com.google.gson.H h9) {
        return new com.google.gson.I() { // from class: com.google.gson.internal.bind.TypeAdapters$30
            @Override // com.google.gson.I
            public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a2) {
                if (c3471a2.equals(c3471a)) {
                    return h9;
                }
                return null;
            }
        };
    }

    public static com.google.gson.I b(Class cls, com.google.gson.H h9) {
        return new TypeAdapters$31(cls, h9);
    }

    public static com.google.gson.I c(Class cls, Class cls2, com.google.gson.H h9) {
        return new TypeAdapters$32(cls, cls2, h9);
    }
}
