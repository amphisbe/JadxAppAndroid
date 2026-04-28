package com.hjq.gson.factory.element;

import b7.InterfaceC0980a;
import com.google.gson.H;
import com.google.gson.I;
import com.google.gson.InterfaceC3031i;
import com.google.gson.internal.Excluder;
import com.google.gson.o;
import com.hjq.gson.factory.constructor.MainConstructor;
import com.hjq.gson.factory.other.ReflectiveTypeUtils;
import f7.C3471a;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ReflectiveTypeAdapterFactory implements I {
    private final Excluder mExcluder;
    private final InterfaceC3031i mFieldNamingPolicy;
    private final MainConstructor mMainConstructor;

    public ReflectiveTypeAdapterFactory(MainConstructor mainConstructor, InterfaceC3031i interfaceC3031i, Excluder excluder) {
        this.mMainConstructor = mainConstructor;
        this.mFieldNamingPolicy = interfaceC3031i;
        this.mExcluder = excluder;
    }

    private boolean excludeField(Field field, boolean z3) {
        return excludeField(field, z3, this.mExcluder);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b8, code lost:
    
        r4 = new f7.C3471a<>(c7.AbstractC1079d.l(r9, r4, r4.getGenericSuperclass(), new java.util.HashMap()));
        r4 = r4.f31913a;
        r2 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.Map<java.lang.String, com.hjq.gson.factory.other.ReflectiveFieldBound> getBoundFields(com.google.gson.o r25, f7.C3471a<?> r26, java.lang.Class<?> r27) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hjq.gson.factory.element.ReflectiveTypeAdapterFactory.getBoundFields(com.google.gson.o, f7.a, java.lang.Class):java.util.Map");
    }

    private List<String> getFieldNames(Field field) {
        return ReflectiveTypeUtils.getFieldNames(this.mFieldNamingPolicy, field);
    }

    @Override // com.google.gson.I
    public <T> H create(o oVar, C3471a<T> c3471a) {
        Class<?> cls = c3471a.f31913a;
        if (ReflectiveTypeUtils.containsClass(cls)) {
            return null;
        }
        Type type = c3471a.f31914b;
        if ((type instanceof GenericArrayType) || (((type instanceof Class) && ((Class) type).isArray()) || !Object.class.isAssignableFrom(cls) || Collection.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls) || ((InterfaceC0980a) cls.getAnnotation(InterfaceC0980a.class)) != null)) {
            return null;
        }
        if (Enum.class.isAssignableFrom(cls) && cls != Enum.class) {
            return null;
        }
        ReflectiveTypeAdapter reflectiveTypeAdapter = new ReflectiveTypeAdapter(this.mMainConstructor.get(oVar, c3471a), getBoundFields(oVar, c3471a, cls));
        reflectiveTypeAdapter.setReflectiveType(c3471a, null);
        return reflectiveTypeAdapter;
    }

    private static boolean excludeField(Field field, boolean z3, Excluder excluder) {
        return (excluder.a(field.getType(), z3) || excluder.b(field, z3)) ? false : true;
    }
}
