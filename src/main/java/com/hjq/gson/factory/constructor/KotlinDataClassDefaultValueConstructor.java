package com.hjq.gson.factory.constructor;

import J4.i;
import K9.AbstractC0522f;
import K9.p;
import K9.q;
import S3.b;
import ba.InterfaceC0984A;
import ba.InterfaceC0999d;
import ba.InterfaceC1000e;
import ba.InterfaceC1002g;
import ba.InterfaceC1003h;
import ba.InterfaceC1010o;
import ba.InterfaceC1012q;
import ba.InterfaceC1014s;
import ba.z;
import c7.m;
import com.bumptech.glide.d;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.o;
import ea.B0;
import ea.C3379A;
import ea.C3405w;
import ea.I;
import ea.Y;
import ea.r;
import ea.r0;
import f7.C3471a;
import fa.InterfaceC3487g;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ka.InterfaceC3816k;
import ka.InterfaceC3827v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u0015*\b\b\u0000\u0010\u0002*\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003:\u0002\u0015\u0016B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0018\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/hjq/gson/factory/constructor/KotlinDataClassDefaultValueConstructor;", "", "T", "Lc7/m;", "Lcom/hjq/gson/factory/constructor/MainConstructor;", "mainConstructor", "Lcom/google/gson/o;", "gson", "Ljava/lang/Class;", "rawType", "<init>", "(Lcom/hjq/gson/factory/constructor/MainConstructor;Lcom/google/gson/o;Ljava/lang/Class;)V", "Lba/A;", "type", "getTypeDefaultValue", "(Lba/A;)Ljava/lang/Object;", "construct", "()Ljava/lang/Object;", "Lcom/hjq/gson/factory/constructor/MainConstructor;", "Lcom/google/gson/o;", "Ljava/lang/Class;", "Companion", "IndexedParameterMap", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class KotlinDataClassDefaultValueConstructor<T> implements m {
    private final o gson;
    private final MainConstructor mainConstructor;
    private final Class<?> rawType;
    private static final Object ABSENT_VALUE = new Object();

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0004\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R(\u0010\u0019\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00160\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/hjq/gson/factory/constructor/KotlinDataClassDefaultValueConstructor$IndexedParameterMap;", "LK9/f;", "Lba/q;", "", "", "parameterKeys", "", "parameterValues", "<init>", "(Ljava/util/List;[Ljava/lang/Object;)V", "key", AppMeasurementSdk.ConditionalUserProperty.VALUE, "put", "(Lba/q;Ljava/lang/Object;)Ljava/lang/Object;", "", "containsKey", "(Lba/q;)Z", "get", "(Lba/q;)Ljava/lang/Object;", "Ljava/util/List;", "[Ljava/lang/Object;", "", "", "getEntries", "()Ljava/util/Set;", "entries", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class IndexedParameterMap extends AbstractC0522f {
        private final List<InterfaceC1012q> parameterKeys;
        private final Object[] parameterValues;

        /* JADX WARN: Multi-variable type inference failed */
        public IndexedParameterMap(List<? extends InterfaceC1012q> parameterKeys, Object[] parameterValues) {
            Intrinsics.checkNotNullParameter(parameterKeys, "parameterKeys");
            Intrinsics.checkNotNullParameter(parameterValues, "parameterValues");
            this.parameterKeys = parameterKeys;
            this.parameterValues = parameterValues;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof InterfaceC1012q) {
                return containsKey((InterfaceC1012q) obj);
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object get(Object obj) {
            if (obj instanceof InterfaceC1012q) {
                return get((InterfaceC1012q) obj);
            }
            return null;
        }

        @Override // K9.AbstractC0522f
        public Set<Map.Entry<InterfaceC1012q, Object>> getEntries() {
            List<InterfaceC1012q> list = this.parameterKeys;
            ArrayList arrayList = new ArrayList(q.k0(list, 10));
            int i7 = 0;
            for (T t10 : list) {
                int i9 = i7 + 1;
                if (i7 < 0) {
                    p.j0();
                    throw null;
                }
                arrayList.add(new AbstractMap.SimpleEntry((InterfaceC1012q) t10, this.parameterValues[i7]));
                i7 = i9;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (T t11 : arrayList) {
                if (((AbstractMap.SimpleEntry) t11).getValue() != KotlinDataClassDefaultValueConstructor.ABSENT_VALUE) {
                    linkedHashSet.add(t11);
                }
            }
            return linkedHashSet;
        }

        public /* bridge */ Object getOrDefault(InterfaceC1012q interfaceC1012q, Object obj) {
            return super.getOrDefault((Object) interfaceC1012q, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(InterfaceC1012q key, Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }

        public /* bridge */ Object remove(InterfaceC1012q interfaceC1012q) {
            return super.remove((Object) interfaceC1012q);
        }

        public boolean containsKey(InterfaceC1012q key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return this.parameterValues[((Y) key).f31518b] != KotlinDataClassDefaultValueConstructor.ABSENT_VALUE;
        }

        public Object get(InterfaceC1012q key) {
            Intrinsics.checkNotNullParameter(key, "key");
            Object obj = this.parameterValues[((Y) key).f31518b];
            if (obj != KotlinDataClassDefaultValueConstructor.ABSENT_VALUE) {
                return obj;
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof InterfaceC1012q) ? obj2 : getOrDefault((InterfaceC1012q) obj, obj2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object remove(Object obj) {
            if (obj instanceof InterfaceC1012q) {
                return remove((InterfaceC1012q) obj);
            }
            return null;
        }

        public /* bridge */ boolean remove(InterfaceC1012q interfaceC1012q, Object obj) {
            return super.remove((Object) interfaceC1012q, obj);
        }

        @Override // java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if (obj instanceof InterfaceC1012q) {
                return remove((InterfaceC1012q) obj, obj2);
            }
            return false;
        }
    }

    public KotlinDataClassDefaultValueConstructor(MainConstructor mainConstructor, o gson, Class<?> rawType) {
        Intrinsics.checkNotNullParameter(mainConstructor, "mainConstructor");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(rawType, "rawType");
        this.mainConstructor = mainConstructor;
        this.gson = gson;
        this.rawType = rawType;
    }

    private final Object getTypeDefaultValue(InterfaceC0984A type) {
        InterfaceC1000e classifier = type.getClassifier();
        if (Intrinsics.areEqual(classifier, Reflection.getOrCreateKotlinClass(String.class))) {
            return "";
        }
        if (Intrinsics.areEqual(classifier, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            return Boolean.FALSE;
        }
        if (Intrinsics.areEqual(classifier, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
            return 0;
        }
        if (Intrinsics.areEqual(classifier, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            return 0L;
        }
        if (Intrinsics.areEqual(classifier, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            return Float.valueOf(0.0f);
        }
        if (Intrinsics.areEqual(classifier, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            return Double.valueOf(0.0d);
        }
        if (Intrinsics.areEqual(classifier, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
            return (short) 0;
        }
        if (Intrinsics.areEqual(classifier, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
            return (byte) 0;
        }
        if (Intrinsics.areEqual(classifier, Reflection.getOrCreateKotlinClass(Character.TYPE))) {
            return (char) 0;
        }
        Intrinsics.checkNotNullParameter(type, "<this>");
        Type javaType = ((r0) type).getJavaType();
        if (javaType == null) {
            javaType = b.x(type);
        }
        m mVar = this.mainConstructor.get(this.gson, new C3471a<>(javaType));
        if (mVar == null) {
            return null;
        }
        return mVar.construct();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [J9.g, java.lang.Object] */
    @Override // c7.m
    public T construct() {
        T next;
        InterfaceC3487g interfaceC3487gC;
        InterfaceC3487g interfaceC3487gE;
        InterfaceC0999d interfaceC0999dB = d.B(this.rawType);
        Intrinsics.checkNotNullParameter(interfaceC0999dB, "<this>");
        C3405w c3405w = (C3405w) ((C3379A) interfaceC0999dB).f31474c.getValue();
        c3405w.getClass();
        z zVar = C3405w.f31624o[4];
        Object objInvoke = c3405w.f31628f.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        Iterator<T> it = ((Collection) objInvoke).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            InterfaceC1002g interfaceC1002g = (InterfaceC1002g) next;
            Intrinsics.checkNotNull(interfaceC1002g, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl");
            InterfaceC3827v interfaceC3827vF = ((I) interfaceC1002g).f();
            Intrinsics.checkNotNull(interfaceC3827vF, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ConstructorDescriptor");
            if (((InterfaceC3816k) interfaceC3827vF).Q()) {
                break;
            }
        }
        InterfaceC1002g interfaceC1002g2 = (InterfaceC1002g) next;
        if (interfaceC1002g2 == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(interfaceC1002g2, "<this>");
        boolean z3 = true;
        if (interfaceC1002g2 instanceof InterfaceC1010o) {
            z zVar2 = (z) interfaceC1002g2;
            Field fieldI = i.i(zVar2);
            if (fieldI != null) {
                fieldI.setAccessible(true);
            }
            Intrinsics.checkNotNullParameter(zVar2, "<this>");
            Method methodJ = i.j(zVar2.getGetter());
            if (methodJ != null) {
                methodJ.setAccessible(true);
            }
            InterfaceC1010o interfaceC1010o = (InterfaceC1010o) interfaceC1002g2;
            Intrinsics.checkNotNullParameter(interfaceC1010o, "<this>");
            Method methodJ2 = i.j(interfaceC1010o.getSetter());
            if (methodJ2 != null) {
                methodJ2.setAccessible(true);
            }
        } else if (interfaceC1002g2 instanceof z) {
            z zVar3 = (z) interfaceC1002g2;
            Field fieldI2 = i.i(zVar3);
            if (fieldI2 != null) {
                fieldI2.setAccessible(true);
            }
            Intrinsics.checkNotNullParameter(zVar3, "<this>");
            Method methodJ3 = i.j(zVar3.getGetter());
            if (methodJ3 != null) {
                methodJ3.setAccessible(true);
            }
        } else if (interfaceC1002g2 instanceof InterfaceC1014s) {
            Field fieldI3 = i.i(((InterfaceC1014s) interfaceC1002g2).a());
            if (fieldI3 != null) {
                fieldI3.setAccessible(true);
            }
            Method methodJ4 = i.j(interfaceC1002g2);
            if (methodJ4 != null) {
                methodJ4.setAccessible(true);
            }
        } else if (interfaceC1002g2 instanceof InterfaceC1003h) {
            Field fieldI4 = i.i(((InterfaceC1003h) interfaceC1002g2).a());
            if (fieldI4 != null) {
                fieldI4.setAccessible(true);
            }
            Method methodJ5 = i.j(interfaceC1002g2);
            if (methodJ5 != null) {
                methodJ5.setAccessible(true);
            }
        } else {
            Method methodJ6 = i.j(interfaceC1002g2);
            if (methodJ6 != null) {
                methodJ6.setAccessible(true);
            }
            r rVarA = B0.a(interfaceC1002g2);
            Object objB = (rVarA == null || (interfaceC3487gE = rVarA.e()) == null) ? null : interfaceC3487gE.b();
            AccessibleObject accessibleObject = objB instanceof AccessibleObject ? (AccessibleObject) objB : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(true);
            }
            Intrinsics.checkNotNullParameter(interfaceC1002g2, "<this>");
            r rVarA2 = B0.a(interfaceC1002g2);
            Member memberB = (rVarA2 == null || (interfaceC3487gC = rVarA2.c()) == null) ? null : interfaceC3487gC.b();
            Constructor constructor = memberB instanceof Constructor ? (Constructor) memberB : null;
            if (constructor != null) {
                constructor.setAccessible(true);
            }
        }
        int size = interfaceC1002g2.getParameters().size();
        Object[] objArr = new Object[size];
        for (int i7 = 0; i7 < size; i7++) {
            objArr[i7] = ABSENT_VALUE;
        }
        if (size > 0) {
            int i9 = 0;
            while (true) {
                int i10 = i9 + 1;
                if (objArr[i9] == ABSENT_VALUE) {
                    Y y10 = (Y) ((InterfaceC1012q) interfaceC1002g2.getParameters().get(i9));
                    if (y10.c()) {
                        z3 = false;
                    } else if (y10.b().f31604a.m0()) {
                        objArr[i9] = null;
                    } else {
                        objArr[i9] = getTypeDefaultValue(y10.b());
                    }
                }
                if (i10 >= size) {
                    break;
                }
                i9 = i10;
            }
        }
        T t10 = z3 ? (T) interfaceC1002g2.call(Arrays.copyOf(objArr, size)) : (T) interfaceC1002g2.callBy(new IndexedParameterMap(interfaceC1002g2.getParameters(), objArr));
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of com.hjq.gson.factory.constructor.KotlinDataClassDefaultValueConstructor");
    }
}
