package com.hjq.gson.factory.element;

import c7.AbstractC1079d;
import com.google.gson.H;
import com.google.gson.I;
import com.google.gson.internal.bind.Y;
import com.google.gson.o;
import com.hjq.gson.factory.constructor.MainConstructor;
import f7.C3471a;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MapTypeAdapterFactory implements I {
    final boolean mComplexMapKeySerialization;
    private final MainConstructor mMainConstructor;

    public MapTypeAdapterFactory(MainConstructor mainConstructor, boolean z3) {
        this.mMainConstructor = mainConstructor;
        this.mComplexMapKeySerialization = z3;
    }

    private H getKeyAdapter(o oVar, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? Y.f20553c : oVar.d(new C3471a(type));
    }

    @Override // com.google.gson.I
    public <T> H create(o oVar, C3471a<T> c3471a) {
        Type type = c3471a.f31914b;
        if (!Map.class.isAssignableFrom(c3471a.f31913a)) {
            return null;
        }
        Type[] typeArrH = AbstractC1079d.h(type, AbstractC1079d.i(type));
        MapTypeAdapter mapTypeAdapter = new MapTypeAdapter(oVar, typeArrH[0], getKeyAdapter(oVar, typeArrH[0]), typeArrH[1], oVar.d(new C3471a(typeArrH[1])), this.mMainConstructor.get(oVar, c3471a), this.mComplexMapKeySerialization);
        mapTypeAdapter.setReflectiveType(c3471a, null);
        return mapTypeAdapter;
    }
}
