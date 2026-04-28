package com.google.gson.internal.bind;

import f7.C3471a;

/* JADX INFO: loaded from: classes3.dex */
class TypeAdapters$34 implements com.google.gson.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f20546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.gson.H f20547b;

    public TypeAdapters$34(Class cls, com.google.gson.H h9) {
        this.f20546a = cls;
        this.f20547b = h9;
    }

    @Override // com.google.gson.I
    public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a) {
        Class<?> cls = c3471a.f31913a;
        if (this.f20546a.isAssignableFrom(cls)) {
            return new O(this, cls);
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Factory[typeHierarchy=");
        Z1.a.x(this.f20546a, sb2, ",adapter=");
        sb2.append(this.f20547b);
        sb2.append("]");
        return sb2.toString();
    }
}
