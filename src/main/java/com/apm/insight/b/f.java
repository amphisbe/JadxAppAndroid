package com.apm.insight.b;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile f f12870a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static g f12871c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f12872b;

    private f(Context context) {
        this.f12872b = new b(context);
        g gVar = new g();
        f12871c = gVar;
        gVar.a();
    }

    public static f a(Context context) {
        if (f12870a == null) {
            synchronized (f.class) {
                try {
                    if (f12870a == null) {
                        f12870a = new f(context);
                    }
                } finally {
                }
            }
        }
        return f12870a;
    }

    public static g b() {
        return f12871c;
    }

    public final void c() {
        this.f12872b.a();
    }

    public final void d() {
        this.f12872b.b();
    }

    public final b a() {
        return this.f12872b;
    }
}
