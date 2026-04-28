package com.google.gson.internal.bind;

import f7.C3471a;

/* JADX INFO: loaded from: classes3.dex */
class ObjectTypeAdapter$1 implements com.google.gson.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.gson.G f20529a;

    public ObjectTypeAdapter$1(com.google.gson.G g10) {
        this.f20529a = g10;
    }

    @Override // com.google.gson.I
    public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a) {
        if (c3471a.f31913a == Object.class) {
            return new C3042k(oVar, this.f20529a);
        }
        return null;
    }
}
