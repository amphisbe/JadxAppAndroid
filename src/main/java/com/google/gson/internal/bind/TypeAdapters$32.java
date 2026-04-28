package com.google.gson.internal.bind;

import f7.C3471a;

/* JADX INFO: loaded from: classes3.dex */
class TypeAdapters$32 implements com.google.gson.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f20542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f20543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.gson.H f20544c;

    public TypeAdapters$32(Class cls, Class cls2, com.google.gson.H h9) {
        this.f20542a = cls;
        this.f20543b = cls2;
        this.f20544c = h9;
    }

    @Override // com.google.gson.I
    public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a) {
        Class cls = c3471a.f31913a;
        if (cls == this.f20542a || cls == this.f20543b) {
            return this.f20544c;
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Factory[type=");
        Z1.a.x(this.f20543b, sb2, "+");
        Z1.a.x(this.f20542a, sb2, ",adapter=");
        sb2.append(this.f20544c);
        sb2.append("]");
        return sb2.toString();
    }
}
