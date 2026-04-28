package com.google.gson.internal.bind;

import java.util.Date;

/* JADX INFO: renamed from: com.google.gson.internal.bind.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3034c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C3033b f20578b = new C3033b(Date.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f20579a;

    public AbstractC3034c(Class cls) {
        this.f20579a = cls;
    }

    public final com.google.gson.I a(int i7, int i9) {
        C3035d c3035d = new C3035d(this, i7, i9);
        com.google.gson.I i10 = Y.f20551a;
        return new TypeAdapters$31(this.f20579a, c3035d);
    }

    public abstract Date b(Date date);
}
