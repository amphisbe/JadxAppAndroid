package com.google.gson;

import F0.C0455b;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.C3032a;
import com.google.gson.internal.bind.C3035d;
import com.google.gson.internal.bind.C3041j;
import com.google.gson.internal.bind.C3042k;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.M;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.Y;
import f7.C3471a;
import g7.C3517a;
import g7.C3519c;
import g7.C3520d;
import g7.EnumC3518b;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final j f20653u = j.f20644d;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final EnumC3030h f20654v = EnumC3030h.f20514a;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final F f20655w = F.f20511a;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final F f20656x = F.f20512b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadLocal f20657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f20658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0455b f20659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JsonAdapterAnnotationTypeAdapterFactory f20660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f20661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Excluder f20662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final EnumC3030h f20663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f20664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f20665i;
    public final boolean j;
    public final j k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f20666l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f20667m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f20668n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List f20669o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final List f20670p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final G f20671q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final F f20672r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List f20673s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f20674t;

    public o() {
        this(Excluder.f20516c, f20654v, Collections.emptyMap(), false, true, f20653u, true, 1, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), f20655w, f20656x, Collections.emptyList());
    }

    public static void a(double d9) {
        if (Double.isNaN(d9) || Double.isInfinite(d9)) {
            throw new IllegalArgumentException(d9 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final Object b(Reader reader, C3471a c3471a) {
        Object obj;
        C3517a c3517a = new C3517a(reader);
        c3517a.c0(2);
        int i7 = c3517a.f32361o;
        boolean z3 = true;
        if (i7 == 2) {
            c3517a.f32361o = 1;
        }
        try {
            try {
                try {
                    try {
                        try {
                            c3517a.Z();
                            z3 = false;
                            obj = d(c3471a).read(c3517a);
                        } catch (AssertionError e2) {
                            throw new AssertionError("AssertionError (GSON 2.11.0): " + e2.getMessage(), e2);
                        }
                    } catch (EOFException e10) {
                        if (!z3) {
                            throw new y(e10);
                        }
                        c3517a.c0(i7);
                        obj = null;
                    }
                    if (obj != null) {
                        try {
                            if (c3517a.Z() != EnumC3518b.j) {
                                throw new y("JSON document was not fully consumed.");
                            }
                        } catch (C3520d e11) {
                            throw new y(e11);
                        } catch (IOException e12) {
                            throw new t(e12);
                        }
                    }
                    return obj;
                } catch (IllegalStateException e13) {
                    throw new y(e13);
                }
            } catch (IOException e14) {
                throw new y(e14);
            }
        } finally {
            c3517a.c0(i7);
        }
    }

    public final Object c(String str, Type type) {
        C3471a c3471a = new C3471a(type);
        if (str == null) {
            return null;
        }
        return b(new StringReader(str), c3471a);
    }

    public final H d(C3471a c3471a) {
        boolean z3;
        Objects.requireNonNull(c3471a, "type must not be null");
        ConcurrentHashMap concurrentHashMap = this.f20658b;
        H h9 = (H) concurrentHashMap.get(c3471a);
        if (h9 != null) {
            return h9;
        }
        ThreadLocal threadLocal = this.f20657a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z3 = true;
        } else {
            H h10 = (H) map.get(c3471a);
            if (h10 != null) {
                return h10;
            }
            z3 = false;
        }
        try {
            n nVar = new n();
            map.put(c3471a, nVar);
            Iterator it = this.f20661e.iterator();
            H hCreate = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                hCreate = ((I) it.next()).create(this, c3471a);
                if (hCreate != null) {
                    if (nVar.f20652a != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    nVar.f20652a = hCreate;
                    map.put(c3471a, hCreate);
                }
            }
            if (z3) {
                threadLocal.remove();
            }
            if (hCreate != null) {
                if (z3) {
                    concurrentHashMap.putAll(map);
                }
                return hCreate;
            }
            throw new IllegalArgumentException("GSON (2.11.0) cannot handle " + c3471a);
        } catch (Throwable th) {
            if (z3) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.gson.H e(com.google.gson.I r7, f7.C3471a r8) {
        /*
            r6 = this;
            java.lang.String r0 = "skipPast must not be null"
            java.util.Objects.requireNonNull(r7, r0)
            java.lang.String r0 = "type must not be null"
            java.util.Objects.requireNonNull(r8, r0)
            com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory r0 = r6.f20660d
            r0.getClass()
            com.google.gson.I r1 = com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory.f20520c
            if (r7 != r1) goto L14
            goto L57
        L14:
            java.util.concurrent.ConcurrentHashMap r1 = r0.f20523b
            java.lang.Class r2 = r8.f31913a
            java.lang.Object r3 = r1.get(r2)
            com.google.gson.I r3 = (com.google.gson.I) r3
            if (r3 == 0) goto L23
            if (r3 != r7) goto L58
            goto L57
        L23:
            java.lang.Class<b7.a> r3 = b7.InterfaceC0980a.class
            java.lang.annotation.Annotation r3 = r2.getAnnotation(r3)
            b7.a r3 = (b7.InterfaceC0980a) r3
            if (r3 != 0) goto L2e
            goto L58
        L2e:
            java.lang.Class r3 = r3.value()
            java.lang.Class<com.google.gson.I> r4 = com.google.gson.I.class
            boolean r4 = r4.isAssignableFrom(r3)
            if (r4 != 0) goto L3b
            goto L58
        L3b:
            F0.b r4 = r0.f20522a
            f7.a r5 = new f7.a
            r5.<init>(r3)
            c7.m r3 = r4.f(r5)
            java.lang.Object r3 = r3.construct()
            com.google.gson.I r3 = (com.google.gson.I) r3
            java.lang.Object r1 = r1.putIfAbsent(r2, r3)
            com.google.gson.I r1 = (com.google.gson.I) r1
            if (r1 == 0) goto L55
            r3 = r1
        L55:
            if (r3 != r7) goto L58
        L57:
            r7 = r0
        L58:
            java.util.List r0 = r6.f20661e
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L5f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L78
            java.lang.Object r2 = r0.next()
            com.google.gson.I r2 = (com.google.gson.I) r2
            if (r1 != 0) goto L71
            if (r2 != r7) goto L5f
            r1 = 1
            goto L5f
        L71:
            com.google.gson.H r2 = r2.create(r6, r8)
            if (r2 == 0) goto L5f
            return r2
        L78:
            if (r1 != 0) goto L7f
            com.google.gson.H r7 = r6.d(r8)
            return r7
        L7f:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GSON cannot serialize or deserialize "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.o.e(com.google.gson.I, f7.a):com.google.gson.H");
    }

    public final C3519c f(Writer writer) {
        C3519c c3519c = new C3519c(writer);
        c3519c.u(this.k);
        c3519c.f32382i = this.j;
        c3519c.w(2);
        c3519c.k = this.f20665i;
        return c3519c;
    }

    public final String g(s sVar) {
        StringWriter stringWriter = new StringWriter();
        try {
            j(sVar, f(stringWriter));
            return stringWriter.toString();
        } catch (IOException e2) {
            throw new t(e2);
        }
    }

    public final String h(Class cls, Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            k(obj, cls, f(stringWriter));
            return stringWriter.toString();
        } catch (IOException e2) {
            throw new t(e2);
        }
    }

    public final String i(Object obj) {
        return obj == null ? g(u.f20689a) : h(obj.getClass(), obj);
    }

    public final void j(s sVar, C3519c c3519c) {
        int i7 = c3519c.f32381h;
        boolean z3 = c3519c.f32382i;
        boolean z7 = c3519c.k;
        c3519c.f32382i = this.j;
        c3519c.k = this.f20665i;
        if (i7 == 2) {
            c3519c.f32381h = 1;
        }
        try {
            try {
                Y.f20574z.getClass();
                M.b(sVar, c3519c);
                c3519c.w(i7);
                c3519c.f32382i = z3;
                c3519c.k = z7;
            } catch (IOException e2) {
                throw new t(e2);
            } catch (AssertionError e10) {
                throw new AssertionError("AssertionError (GSON 2.11.0): " + e10.getMessage(), e10);
            }
        } catch (Throwable th) {
            c3519c.w(i7);
            c3519c.f32382i = z3;
            c3519c.k = z7;
            throw th;
        }
    }

    public final void k(Object obj, Class cls, C3519c c3519c) {
        H hD = d(new C3471a(cls));
        int i7 = c3519c.f32381h;
        if (i7 == 2) {
            c3519c.f32381h = 1;
        }
        boolean z3 = c3519c.f32382i;
        boolean z7 = c3519c.k;
        c3519c.f32382i = this.j;
        c3519c.k = this.f20665i;
        try {
            try {
                hD.write(c3519c, obj);
            } catch (IOException e2) {
                throw new t(e2);
            } catch (AssertionError e10) {
                throw new AssertionError("AssertionError (GSON 2.11.0): " + e10.getMessage(), e10);
            }
        } finally {
            c3519c.w(i7);
            c3519c.f32382i = z3;
            c3519c.k = z7;
        }
    }

    public final String toString() {
        return "{serializeNulls:" + this.f20665i + ",factories:" + this.f20661e + ",instanceCreators:" + this.f20659c + "}";
    }

    public o(Excluder excluder, EnumC3030h enumC3030h, Map map, boolean z3, boolean z7, j jVar, boolean z10, int i7, int i9, int i10, List list, List list2, List list3, G g10, F f5, List list4) {
        H lVar;
        I iA;
        this.f20657a = new ThreadLocal();
        this.f20658b = new ConcurrentHashMap();
        this.f20662f = excluder;
        this.f20663g = enumC3030h;
        this.f20664h = map;
        C0455b c0455b = new C0455b(map, z10, list4);
        this.f20659c = c0455b;
        this.f20665i = z3;
        this.j = z7;
        this.k = jVar;
        this.f20666l = z10;
        this.f20674t = i7;
        this.f20667m = i9;
        this.f20668n = i10;
        this.f20669o = list;
        this.f20670p = list2;
        this.f20671q = g10;
        this.f20672r = f5;
        this.f20673s = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Y.f20549A);
        arrayList.add(C3042k.a(g10));
        arrayList.add(excluder);
        arrayList.addAll(list3);
        arrayList.add(Y.f20564p);
        arrayList.add(Y.f20557g);
        arrayList.add(Y.f20554d);
        arrayList.add(Y.f20555e);
        arrayList.add(Y.f20556f);
        if (i7 == 1) {
            lVar = Y.k;
        } else {
            lVar = new l();
        }
        arrayList.add(Y.c(Long.TYPE, Long.class, lVar));
        arrayList.add(Y.c(Double.TYPE, Double.class, new k(0)));
        arrayList.add(Y.c(Float.TYPE, Float.class, new k(1)));
        if (f5 == F.f20512b) {
            iA = C3041j.f20598b;
        } else {
            iA = C3041j.a(f5);
        }
        arrayList.add(iA);
        arrayList.add(Y.f20558h);
        arrayList.add(Y.f20559i);
        arrayList.add(Y.b(AtomicLong.class, new m(lVar, 0).nullSafe()));
        arrayList.add(Y.b(AtomicLongArray.class, new m(lVar, 1).nullSafe()));
        arrayList.add(Y.j);
        arrayList.add(Y.f20560l);
        arrayList.add(Y.f20565q);
        arrayList.add(Y.f20566r);
        arrayList.add(Y.b(BigDecimal.class, Y.f20561m));
        arrayList.add(Y.b(BigInteger.class, Y.f20562n));
        arrayList.add(Y.b(c7.h.class, Y.f20563o));
        arrayList.add(Y.f20567s);
        arrayList.add(Y.f20568t);
        arrayList.add(Y.f20570v);
        arrayList.add(Y.f20571w);
        arrayList.add(Y.f20573y);
        arrayList.add(Y.f20569u);
        arrayList.add(Y.f20552b);
        arrayList.add(C3035d.f20580c);
        arrayList.add(Y.f20572x);
        if (com.google.gson.internal.sql.e.f20638a) {
            arrayList.add(com.google.gson.internal.sql.e.f20642e);
            arrayList.add(com.google.gson.internal.sql.e.f20641d);
            arrayList.add(com.google.gson.internal.sql.e.f20643f);
        }
        arrayList.add(C3032a.f20575c);
        arrayList.add(Y.f20551a);
        arrayList.add(new CollectionTypeAdapterFactory(c0455b));
        arrayList.add(new MapTypeAdapterFactory(c0455b));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(c0455b);
        this.f20660d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(Y.f20550B);
        arrayList.add(new ReflectiveTypeAdapterFactory(c0455b, enumC3030h, excluder, jsonAdapterAnnotationTypeAdapterFactory, list4));
        this.f20661e = Collections.unmodifiableList(arrayList);
    }
}
