package com.facebook;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f19442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f19443d;

    public K(boolean z3, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f19440a = z3;
        this.f19441b = key;
    }

    public final boolean a() {
        Boolean bool = this.f19442c;
        return bool == null ? this.f19440a : bool.booleanValue();
    }
}
