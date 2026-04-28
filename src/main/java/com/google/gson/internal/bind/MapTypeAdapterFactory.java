package com.google.gson.internal.bind;

import F0.C0455b;
import c7.AbstractC1079d;
import f7.C3471a;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class MapTypeAdapterFactory implements com.google.gson.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0455b f20524a;

    public MapTypeAdapterFactory(C0455b c0455b) {
        this.f20524a = c0455b;
    }

    @Override // com.google.gson.I
    public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a) {
        Type type = c3471a.f31914b;
        Class cls = c3471a.f31913a;
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        Type[] typeArrH = AbstractC1079d.h(type, cls);
        Type type2 = typeArrH[0];
        return new C3040i(this, oVar, typeArrH[0], (type2 == Boolean.TYPE || type2 == Boolean.class) ? Y.f20553c : oVar.d(new C3471a(type2)), typeArrH[1], oVar.d(new C3471a(typeArrH[1])), this.f20524a.f(c3471a));
    }
}
