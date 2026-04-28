package com.bykv.vk.openvk.preload.a;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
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
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.bykv.vk.openvk.preload.a.c.a<?> f16834a = com.bykv.vk.openvk.preload.a.c.a.a(Object.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadLocal<Map<com.bykv.vk.openvk.preload.a.c.a<?>, a<?>>> f16835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<com.bykv.vk.openvk.preload.a.c.a<?>, r<?>> f16836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.b.b f16837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.b.a.d f16838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<s> f16839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f16840g;

    /* JADX WARN: Illegal instructions before constructor call */
    public d() {
        com.bykv.vk.openvk.preload.a.b.c cVar = com.bykv.vk.openvk.preload.a.b.c.f16788a;
        b bVar = b.f16651a;
        Map mapEmptyMap = Collections.emptyMap();
        q qVar = q.f16888a;
        Collections.emptyList();
        Collections.emptyList();
        this(cVar, bVar, mapEmptyMap, true, qVar, Collections.emptyList());
    }

    public static void a(double d9) {
        if (Double.isNaN(d9) || Double.isInfinite(d9)) {
            throw new IllegalArgumentException(d9 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.f16839f + ",instanceCreators:" + this.f16837d + "}";
    }

    public static class a<T> extends r<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private r<T> f16843a;

        public final void a(r<T> rVar) {
            if (this.f16843a != null) {
                throw new AssertionError();
            }
            this.f16843a = rVar;
        }

        @Override // com.bykv.vk.openvk.preload.a.r
        public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            r<T> rVar = this.f16843a;
            if (rVar != null) {
                return rVar.a(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // com.bykv.vk.openvk.preload.a.r
        public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t10) throws IOException {
            r<T> rVar = this.f16843a;
            if (rVar != null) {
                rVar.a(cVar, t10);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public final <T> r<T> a(com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        boolean z3;
        r<T> rVar = (r) this.f16836c.get(aVar == null ? f16834a : aVar);
        if (rVar != null) {
            return rVar;
        }
        Map<com.bykv.vk.openvk.preload.a.c.a<?>, a<?>> map = this.f16835b.get();
        if (map == null) {
            map = new HashMap<>();
            this.f16835b.set(map);
            z3 = true;
        } else {
            z3 = false;
        }
        a<?> aVar2 = map.get(aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            a<?> aVar3 = new a<>();
            map.put(aVar, aVar3);
            Iterator<s> it = this.f16839f.iterator();
            while (it.hasNext()) {
                r<T> rVarA = it.next().a(this, aVar);
                if (rVarA != null) {
                    aVar3.a((r<?>) rVarA);
                    this.f16836c.put(aVar, rVarA);
                    return rVarA;
                }
            }
            throw new IllegalArgumentException("GSON (pangle-v3200) cannot handle ".concat(String.valueOf(aVar)));
        } finally {
            map.remove(aVar);
            if (z3) {
                this.f16835b.remove();
            }
        }
    }

    public d(com.bykv.vk.openvk.preload.a.b.c cVar, c cVar2, Map<Type, f<?>> map, boolean z3, q qVar, List<s> list) {
        final r<Number> rVar;
        this.f16835b = new ThreadLocal<>();
        this.f16836c = new ConcurrentHashMap();
        com.bykv.vk.openvk.preload.a.b.b bVar = new com.bykv.vk.openvk.preload.a.b.b(map);
        this.f16837d = bVar;
        this.f16840g = z3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16711B);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.g.f16679a);
        arrayList.add(cVar);
        arrayList.addAll(list);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16746p);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16739g);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16736d);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16737e);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16738f);
        if (qVar == q.f16888a) {
            rVar = com.bykv.vk.openvk.preload.a.b.a.m.k;
        } else {
            rVar = new r<Number>() { // from class: com.bykv.vk.openvk.preload.a.d.3
                @Override // com.bykv.vk.openvk.preload.a.r
                public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar3, Number number) throws IOException {
                    Number number2 = number;
                    if (number2 == null) {
                        cVar3.h();
                    } else {
                        cVar3.b(number2.toString());
                    }
                }

                @Override // com.bykv.vk.openvk.preload.a.r
                public final /* synthetic */ Number a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                    if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                        aVar.j();
                        return null;
                    }
                    return Long.valueOf(aVar.l());
                }
            };
        }
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(Long.TYPE, Long.class, rVar));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(Double.TYPE, Double.class, new r<Number>() { // from class: com.bykv.vk.openvk.preload.a.d.1
            @Override // com.bykv.vk.openvk.preload.a.r
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar3, Number number) throws IOException {
                Number number2 = number;
                if (number2 == null) {
                    cVar3.h();
                } else {
                    d.a(number2.doubleValue());
                    cVar3.a(number2);
                }
            }

            @Override // com.bykv.vk.openvk.preload.a.r
            public final /* synthetic */ Number a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Double.valueOf(aVar.k());
            }
        }));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(Float.TYPE, Float.class, new r<Number>() { // from class: com.bykv.vk.openvk.preload.a.d.2
            @Override // com.bykv.vk.openvk.preload.a.r
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar3, Number number) throws IOException {
                Number number2 = number;
                if (number2 == null) {
                    cVar3.h();
                } else {
                    d.a(number2.floatValue());
                    cVar3.a(number2);
                }
            }

            @Override // com.bykv.vk.openvk.preload.a.r
            public final /* synthetic */ Number a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Float.valueOf((float) aVar.k());
            }
        }));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16742l);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16740h);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16741i);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(AtomicLong.class, new r<AtomicLong>() { // from class: com.bykv.vk.openvk.preload.a.d.4
            @Override // com.bykv.vk.openvk.preload.a.r
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar3, AtomicLong atomicLong) throws IOException {
                rVar.a(cVar3, Long.valueOf(atomicLong.get()));
            }

            @Override // com.bykv.vk.openvk.preload.a.r
            public final /* synthetic */ AtomicLong a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return new AtomicLong(((Number) rVar.a(aVar)).longValue());
            }
        }.a()));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(AtomicLongArray.class, new r<AtomicLongArray>() { // from class: com.bykv.vk.openvk.preload.a.d.5
            @Override // com.bykv.vk.openvk.preload.a.r
            public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar3, AtomicLongArray atomicLongArray) throws IOException {
                AtomicLongArray atomicLongArray2 = atomicLongArray;
                cVar3.d();
                int length = atomicLongArray2.length();
                for (int i7 = 0; i7 < length; i7++) {
                    rVar.a(cVar3, Long.valueOf(atomicLongArray2.get(i7)));
                }
                cVar3.e();
            }

            @Override // com.bykv.vk.openvk.preload.a.r
            public final /* synthetic */ AtomicLongArray a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                ArrayList arrayList2 = new ArrayList();
                aVar.a();
                while (aVar.e()) {
                    arrayList2.add(Long.valueOf(((Number) rVar.a(aVar)).longValue()));
                }
                aVar.b();
                int size = arrayList2.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i7 = 0; i7 < size; i7++) {
                    atomicLongArray.set(i7, ((Long) arrayList2.get(i7)).longValue());
                }
                return atomicLongArray;
            }
        }.a()));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.j);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16743m);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16747q);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16748r);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(BigDecimal.class, com.bykv.vk.openvk.preload.a.b.a.m.f16744n));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(BigInteger.class, com.bykv.vk.openvk.preload.a.b.a.m.f16745o));
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16749s);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16750t);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16752v);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16753w);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16756z);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16751u);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16734b);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.c.f16671a);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16755y);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.j.f16699a);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.i.f16697a);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16754x);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.a.f16664a);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16733a);
        arrayList.add(new com.bykv.vk.openvk.preload.a.b.a.b(bVar));
        arrayList.add(new com.bykv.vk.openvk.preload.a.b.a.f(bVar));
        com.bykv.vk.openvk.preload.a.b.a.d dVar = new com.bykv.vk.openvk.preload.a.b.a.d(bVar);
        this.f16838e = dVar;
        arrayList.add(dVar);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.f16712C);
        arrayList.add(new com.bykv.vk.openvk.preload.a.b.a.h(bVar, cVar2, cVar));
        this.f16839f = Collections.unmodifiableList(arrayList);
    }

    public final <T> r<T> a(s sVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        if (!this.f16839f.contains(sVar)) {
            sVar = this.f16838e;
        }
        boolean z3 = false;
        for (s sVar2 : this.f16839f) {
            if (z3) {
                r<T> rVarA = sVar2.a(this, aVar);
                if (rVarA != null) {
                    return rVarA;
                }
            } else if (sVar2 == sVar) {
                z3 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize ".concat(String.valueOf(aVar)));
    }

    public final <T> r<T> a(Class<T> cls) {
        return a((com.bykv.vk.openvk.preload.a.c.a) com.bykv.vk.openvk.preload.a.c.a.a((Class) cls));
    }

    public final String a(Object obj) {
        com.bykv.vk.openvk.preload.a.d.c cVarA;
        boolean zA;
        boolean zB;
        boolean zC;
        if (obj == null) {
            k kVar = k.f16885a;
            StringWriter stringWriter = new StringWriter();
            try {
                cVarA = a((Writer) stringWriter);
                zA = cVarA.a();
                cVarA.a(true);
                zB = cVarA.b();
                cVarA.b(this.f16840g);
                zC = cVarA.c();
                cVarA.c(false);
                try {
                    try {
                        com.bykv.vk.openvk.preload.geckox.h.a.a(kVar, cVarA);
                        return stringWriter.toString();
                    } catch (IOException e2) {
                        throw new j(e2);
                    } catch (AssertionError e10) {
                        AssertionError assertionError = new AssertionError("AssertionError (GSON pangle-v3200): " + e10.getMessage());
                        assertionError.initCause(e10);
                        throw assertionError;
                    }
                } finally {
                }
            } catch (IOException e11) {
                throw new j(e11);
            }
        }
        Class<?> cls = obj.getClass();
        StringWriter stringWriter2 = new StringWriter();
        try {
            cVarA = a((Writer) stringWriter2);
            r rVarA = a((com.bykv.vk.openvk.preload.a.c.a) com.bykv.vk.openvk.preload.a.c.a.a((Type) cls));
            zA = cVarA.a();
            cVarA.a(true);
            zB = cVarA.b();
            cVarA.b(this.f16840g);
            zC = cVarA.c();
            cVarA.c(false);
            try {
                try {
                    rVarA.a(cVarA, obj);
                    return stringWriter2.toString();
                } catch (IOException e12) {
                    throw new j(e12);
                } catch (AssertionError e13) {
                    AssertionError assertionError2 = new AssertionError("AssertionError (GSON pangle-v3200): " + e13.getMessage());
                    assertionError2.initCause(e13);
                    throw assertionError2;
                }
            } finally {
            }
        } catch (IOException e14) {
            throw new j(e14);
        }
    }

    private static com.bykv.vk.openvk.preload.a.d.c a(Writer writer) throws IOException {
        com.bykv.vk.openvk.preload.a.d.c cVar = new com.bykv.vk.openvk.preload.a.d.c(writer);
        cVar.c(false);
        return cVar;
    }

    private <T> T a(com.bykv.vk.openvk.preload.a.d.a aVar, Type type) throws j, p {
        boolean zP = aVar.p();
        boolean z3 = true;
        aVar.a(true);
        try {
            try {
                try {
                    aVar.f();
                    z3 = false;
                    return a((com.bykv.vk.openvk.preload.a.c.a) com.bykv.vk.openvk.preload.a.c.a.a(type)).a(aVar);
                } catch (IOException e2) {
                    throw new p(e2);
                } catch (AssertionError e10) {
                    AssertionError assertionError = new AssertionError("AssertionError (GSON pangle-v3200): " + e10.getMessage());
                    assertionError.initCause(e10);
                    throw assertionError;
                }
            } catch (EOFException e11) {
                if (z3) {
                    aVar.a(zP);
                    return null;
                }
                throw new p(e11);
            } catch (IllegalStateException e12) {
                throw new p(e12);
            }
        } finally {
            aVar.a(zP);
        }
    }

    public final <T> T a(Reader reader, Type type) throws j, p {
        com.bykv.vk.openvk.preload.a.d.a aVar = new com.bykv.vk.openvk.preload.a.d.a(reader);
        aVar.a(false);
        T t10 = (T) a(aVar, type);
        if (t10 != null) {
            try {
                if (aVar.f() != com.bykv.vk.openvk.preload.a.d.b.END_DOCUMENT) {
                    throw new j("JSON document was not fully consumed.");
                }
            } catch (com.bykv.vk.openvk.preload.a.d.d e2) {
                throw new p(e2);
            } catch (IOException e10) {
                throw new j(e10);
            }
        }
        return t10;
    }
}
