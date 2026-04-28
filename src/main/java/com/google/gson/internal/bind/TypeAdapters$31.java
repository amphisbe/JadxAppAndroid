package com.google.gson.internal.bind;

import f7.C3471a;

/* JADX INFO: loaded from: classes3.dex */
class TypeAdapters$31 implements com.google.gson.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f20540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.gson.H f20541b;

    public TypeAdapters$31(Class cls, com.google.gson.H h9) {
        this.f20540a = cls;
        this.f20541b = h9;
    }

    @Override // com.google.gson.I
    public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a) {
        if (c3471a.f31913a == this.f20540a) {
            return this.f20541b;
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Factory[type=");
        Z1.a.x(this.f20540a, sb2, ",adapter=");
        sb2.append(this.f20541b);
        sb2.append("]");
        return sb2.toString();
    }
}
