package com.unity3d.scar.adapter.common;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends h {
    public static a a(X8.c cVar) {
        String strL = Z1.a.l("Cannot show ad that is not loaded for placement ", cVar.f8484a);
        return new a(b.f30832s, strL, cVar.f8484a, cVar.f8485b, strL);
    }

    @Override // com.unity3d.scar.adapter.common.h
    public final String getDomain() {
        return "GMA";
    }
}
