package com.iab.omid.library.applovin.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static g f20792b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f20793a;

    private g() {
    }

    public static g b() {
        return f20792b;
    }

    public Context a() {
        return this.f20793a;
    }

    public void a(Context context) {
        this.f20793a = context != null ? context.getApplicationContext() : null;
    }
}
