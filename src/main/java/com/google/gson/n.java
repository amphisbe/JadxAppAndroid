package com.google.gson;

import com.google.gson.internal.bind.AbstractC3048q;
import g7.C3517a;
import g7.C3519c;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends AbstractC3048q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public H f20652a = null;

    @Override // com.google.gson.internal.bind.AbstractC3048q
    public final H a() {
        H h9 = this.f20652a;
        if (h9 != null) {
            return h9;
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        H h9 = this.f20652a;
        if (h9 != null) {
            return h9.read(c3517a);
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) {
        H h9 = this.f20652a;
        if (h9 == null) {
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
        h9.write(c3519c, obj);
    }
}
