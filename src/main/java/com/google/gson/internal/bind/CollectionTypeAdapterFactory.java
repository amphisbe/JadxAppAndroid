package com.google.gson.internal.bind;

import F0.C0455b;
import c7.AbstractC1079d;
import f7.C3471a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class CollectionTypeAdapterFactory implements com.google.gson.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0455b f20519a;

    public CollectionTypeAdapterFactory(C0455b c0455b) {
        this.f20519a = c0455b;
    }

    @Override // com.google.gson.I
    public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a) {
        Type type = c3471a.f31914b;
        Class cls = c3471a.f31913a;
        if (!Collection.class.isAssignableFrom(cls)) {
            return null;
        }
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        AbstractC1079d.b(Collection.class.isAssignableFrom(cls));
        Type typeL = AbstractC1079d.l(type, cls, AbstractC1079d.g(type, cls, Collection.class), new HashMap());
        Class cls2 = typeL instanceof ParameterizedType ? ((ParameterizedType) typeL).getActualTypeArguments()[0] : Object.class;
        return new O(oVar, cls2, oVar.d(new C3471a(cls2)), this.f20519a.f(c3471a));
    }
}
