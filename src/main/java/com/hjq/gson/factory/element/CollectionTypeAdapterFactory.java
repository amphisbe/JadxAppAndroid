package com.hjq.gson.factory.element;

import c7.AbstractC1079d;
import com.google.gson.H;
import com.google.gson.I;
import com.google.gson.o;
import com.hjq.gson.factory.constructor.MainConstructor;
import com.hjq.gson.factory.other.ReflectiveTypeUtils;
import f7.C3471a;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class CollectionTypeAdapterFactory implements I {
    private final MainConstructor mMainConstructor;

    public CollectionTypeAdapterFactory(MainConstructor mainConstructor) {
        this.mMainConstructor = mainConstructor;
    }

    @Override // com.google.gson.I
    public <T> H create(o oVar, C3471a<T> c3471a) {
        Type type = c3471a.f31914b;
        Class cls = c3471a.f31913a;
        if (ReflectiveTypeUtils.containsClass(cls)) {
            return null;
        }
        Type type2 = c3471a.f31914b;
        if ((type2 instanceof GenericArrayType) || (((type2 instanceof Class) && ((Class) type2).isArray()) || !Collection.class.isAssignableFrom(cls))) {
            return null;
        }
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        AbstractC1079d.b(Collection.class.isAssignableFrom(cls));
        Type typeL = AbstractC1079d.l(type, cls, AbstractC1079d.g(type, cls, Collection.class), new HashMap());
        Class cls2 = typeL instanceof ParameterizedType ? ((ParameterizedType) typeL).getActualTypeArguments()[0] : Object.class;
        CollectionTypeAdapter collectionTypeAdapter = new CollectionTypeAdapter(oVar, cls2, oVar.d(new C3471a(cls2)), this.mMainConstructor.get(oVar, c3471a));
        collectionTypeAdapter.setReflectiveType(c3471a, null);
        return collectionTypeAdapter;
    }
}
