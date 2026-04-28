package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.p;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.s;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.b.b f16682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.c f16683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.b.c f16684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.b.b.b f16685d = com.bykv.vk.openvk.preload.a.b.b.b.a();

    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f16694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f16695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f16696c;

        public b(String str, boolean z3, boolean z7) {
            this.f16694a = str;
            this.f16695b = z3;
            this.f16696c = z7;
        }

        public abstract void a(com.bykv.vk.openvk.preload.a.d.a aVar, Object obj) throws IllegalAccessException, IOException;

        public abstract void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IllegalAccessException, IOException;

        public abstract boolean a(Object obj) throws IllegalAccessException, IOException;
    }

    public h(com.bykv.vk.openvk.preload.a.b.b bVar, com.bykv.vk.openvk.preload.a.c cVar, com.bykv.vk.openvk.preload.a.b.c cVar2) {
        this.f16682a = bVar;
        this.f16683b = cVar;
        this.f16684c = cVar2;
    }

    private boolean a(Field field, boolean z3) {
        com.bykv.vk.openvk.preload.a.b.c cVar = this.f16684c;
        return (cVar.a(field.getType(), z3) || cVar.a(field, z3)) ? false : true;
    }

    private List<String> a(Field field) {
        com.bykv.vk.openvk.preload.a.a.b bVar = (com.bykv.vk.openvk.preload.a.a.b) field.getAnnotation(com.bykv.vk.openvk.preload.a.a.b.class);
        if (bVar == null) {
            return Collections.singletonList(this.f16683b.a(field));
        }
        String strA = bVar.a();
        String[] strArrB = bVar.b();
        if (strArrB.length == 0) {
            return Collections.singletonList(strA);
        }
        ArrayList arrayList = new ArrayList(strArrB.length + 1);
        arrayList.add(strA);
        for (String str : strArrB) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public static final class a<T> extends r<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bykv.vk.openvk.preload.a.b.h<T> f16692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, b> f16693b;

        public a(com.bykv.vk.openvk.preload.a.b.h<T> hVar, Map<String, b> map) {
            this.f16692a = hVar;
            this.f16693b = map;
        }

        @Override // com.bykv.vk.openvk.preload.a.r
        public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                aVar.j();
                return null;
            }
            T tA = this.f16692a.a();
            try {
                aVar.c();
                while (aVar.e()) {
                    b bVar = this.f16693b.get(aVar.g());
                    if (bVar == null || !bVar.f16696c) {
                        aVar.n();
                    } else {
                        bVar.a(aVar, tA);
                    }
                }
                aVar.d();
                return tA;
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (IllegalStateException e10) {
                throw new p(e10);
            }
        }

        @Override // com.bykv.vk.openvk.preload.a.r
        public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t10) throws IOException {
            if (t10 == null) {
                cVar.h();
                return;
            }
            cVar.f();
            try {
                for (b bVar : this.f16693b.values()) {
                    if (bVar.a(t10)) {
                        cVar.a(bVar.f16694a);
                        bVar.a(cVar, t10);
                    }
                }
                cVar.g();
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            }
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.s
    public final <T> r<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        Class<? super T> clsA = aVar.a();
        if (Object.class.isAssignableFrom(clsA)) {
            return new a(this.f16682a.a(aVar), a(dVar, aVar, clsA));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    private Map<String, b> a(final com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<?> aVar, Class<?> cls) {
        Class<?> cls2;
        int i7;
        boolean z3;
        int i9;
        Field[] fieldArr;
        com.bykv.vk.openvk.preload.a.c.a<?> aVar2;
        h hVar = this;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type typeB = aVar.b();
        com.bykv.vk.openvk.preload.a.c.a<?> aVarA = aVar;
        Class<?> clsA = cls;
        while (clsA != Object.class) {
            Field[] declaredFields = clsA.getDeclaredFields();
            int length = declaredFields.length;
            boolean z7 = false;
            int i10 = 0;
            while (i10 < length) {
                Field field = declaredFields[i10];
                boolean z10 = true;
                boolean zA = hVar.a(field, true);
                boolean zA2 = hVar.a(field, z7);
                if (zA || zA2) {
                    hVar.f16685d.a(field);
                    Type typeA = com.bykv.vk.openvk.preload.a.b.a.a(aVarA.b(), clsA, field.getGenericType());
                    List<String> listA = hVar.a(field);
                    int size = listA.size();
                    ?? r22 = z7;
                    cls2 = clsA;
                    b bVar = null;
                    while (r22 < size) {
                        com.bykv.vk.openvk.preload.a.c.a<?> aVar3 = aVarA;
                        String str = listA.get(r22);
                        boolean z11 = r22 != 0 ? z7 : zA;
                        final com.bykv.vk.openvk.preload.a.c.a<?> aVarA2 = com.bykv.vk.openvk.preload.a.c.a.a(typeA);
                        Class<? super Object> clsA2 = aVarA2.a();
                        boolean z12 = (clsA2 == null || !clsA2.isPrimitive()) ? z7 : z10;
                        com.bykv.vk.openvk.preload.a.a.a aVar4 = (com.bykv.vk.openvk.preload.a.a.a) field.getAnnotation(com.bykv.vk.openvk.preload.a.a.a.class);
                        r<?> rVarA = aVar4 != null ? d.a(hVar.f16682a, dVar, aVarA2, aVar4) : null;
                        boolean z13 = rVarA != null;
                        if (rVarA == null) {
                            rVarA = dVar.a((com.bykv.vk.openvk.preload.a.c.a) aVarA2);
                        }
                        final r<?> rVar = rVarA;
                        ?? r25 = r22;
                        int i11 = size;
                        List<String> list = listA;
                        final Field field2 = field;
                        Field field3 = field;
                        final boolean z14 = z13;
                        int i12 = i10;
                        int i13 = length;
                        Field[] fieldArr2 = declaredFields;
                        final boolean z15 = z12;
                        b bVar2 = (b) linkedHashMap.put(str, new b(str, z11, zA2) { // from class: com.bykv.vk.openvk.preload.a.b.a.h.1
                            @Override // com.bykv.vk.openvk.preload.a.b.a.h.b
                            public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IllegalAccessException, IOException {
                                (z14 ? rVar : new l(dVar, rVar, aVarA2.b())).a(cVar, field2.get(obj));
                            }

                            @Override // com.bykv.vk.openvk.preload.a.b.a.h.b
                            public final void a(com.bykv.vk.openvk.preload.a.d.a aVar5, Object obj) throws IllegalAccessException, IOException {
                                Object objA = rVar.a(aVar5);
                                if (objA == null && z15) {
                                    return;
                                }
                                field2.set(obj, objA);
                            }

                            @Override // com.bykv.vk.openvk.preload.a.b.a.h.b
                            public final boolean a(Object obj) throws IllegalAccessException, IOException {
                                return this.f16695b && field2.get(obj) != obj;
                            }
                        });
                        if (bVar == null) {
                            bVar = bVar2;
                        }
                        hVar = this;
                        aVarA = aVar3;
                        zA = z11;
                        z10 = true;
                        z7 = false;
                        length = i13;
                        declaredFields = fieldArr2;
                        size = i11;
                        listA = list;
                        field = field3;
                        i10 = i12;
                        r22 = (r25 == true ? 1 : 0) + 1;
                    }
                    i7 = i10;
                    z3 = z7;
                    i9 = length;
                    fieldArr = declaredFields;
                    aVar2 = aVarA;
                    if (bVar != null) {
                        throw new IllegalArgumentException(typeB + " declares multiple JSON fields named " + bVar.f16694a);
                    }
                } else {
                    i7 = i10;
                    z3 = z7;
                    i9 = length;
                    fieldArr = declaredFields;
                    aVar2 = aVarA;
                    cls2 = clsA;
                }
                i10 = i7 + 1;
                hVar = this;
                clsA = cls2;
                aVarA = aVar2;
                z7 = z3;
                length = i9;
                declaredFields = fieldArr;
            }
            Class<?> cls3 = clsA;
            aVarA = com.bykv.vk.openvk.preload.a.c.a.a(com.bykv.vk.openvk.preload.a.b.a.a(aVarA.b(), cls3, cls3.getGenericSuperclass()));
            clsA = aVarA.a();
            hVar = this;
        }
        return linkedHashMap;
    }
}
