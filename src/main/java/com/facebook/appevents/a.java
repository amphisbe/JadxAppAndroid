package com.facebook.appevents;

import java.io.ObjectStreamException;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Serializable {
    private static final long serialVersionUID = -2488473066578201069L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19496b;

    public a(String str, String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.f19495a = str;
        this.f19496b = appId;
    }

    private final Object readResolve() throws ObjectStreamException {
        return new b(this.f19495a, this.f19496b);
    }
}
