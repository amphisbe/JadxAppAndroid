package com.kwai.network.a;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class nh implements fh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22854a;

    public nh(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f22854a = name;
    }

    @Override // com.kwai.network.a.fh
    public abstract Object a(eh ehVar, Object obj);

    public void b(eh ehVar, Object obj) {
        throw new IllegalArgumentException("set not supported on " + this.f22854a);
    }

    public String toString() {
        return this.f22854a;
    }
}
