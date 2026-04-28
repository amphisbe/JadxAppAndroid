package com.google.gson.internal.bind;

import c7.AbstractC1079d;
import f7.C3471a;
import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.gson.internal.bind.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3032a extends com.google.gson.H {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.gson.I f20575c = new com.google.gson.I() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter$1
        @Override // com.google.gson.I
        public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a) {
            Type type = c3471a.f31914b;
            boolean z3 = type instanceof GenericArrayType;
            if (!z3 && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type genericComponentType = z3 ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
            return new C3032a(oVar, oVar.d(new C3471a(genericComponentType)), AbstractC1079d.i(genericComponentType));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f20576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3049s f20577b;

    public C3032a(com.google.gson.o oVar, com.google.gson.H h9, Class cls) {
        this.f20577b = new C3049s(oVar, h9, cls);
        this.f20576a = cls;
    }

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        if (c3517a.Z() == EnumC3518b.f32370i) {
            c3517a.U();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c3517a.d();
        while (c3517a.u()) {
            arrayList.add(((com.google.gson.H) this.f20577b.f20629c).read(c3517a));
        }
        c3517a.m();
        int size = arrayList.size();
        Class cls = this.f20576a;
        if (!cls.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) cls, size);
        for (int i7 = 0; i7 < size; i7++) {
            Array.set(objNewInstance, i7, arrayList.get(i7));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        if (obj == null) {
            c3519c.q();
            return;
        }
        c3519c.h();
        int length = Array.getLength(obj);
        for (int i7 = 0; i7 < length; i7++) {
            this.f20577b.write(c3519c, Array.get(obj, i7));
        }
        c3519c.m();
    }
}
