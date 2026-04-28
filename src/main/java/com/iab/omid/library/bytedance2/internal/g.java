package com.iab.omid.library.bytedance2.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static g f20921b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f20922a;

    private g() {
    }

    public static g b() {
        return f20921b;
    }

    public Context a() {
        return this.f20922a;
    }

    public void a(Context context) {
        this.f20922a = context != null ? context.getApplicationContext() : null;
    }
}
