package com.kuaishou.weapon.p0;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class da {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile da f21298b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f21299a;

    public da(Context context) {
        this.f21299a = context;
    }

    public static da a(Context context) {
        if (f21298b == null) {
            synchronized (da.class) {
                try {
                    if (f21298b == null) {
                        f21298b = new da(context);
                    }
                } finally {
                }
            }
        }
        return f21298b;
    }

    public void a(final int i7) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.da.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    h.a(da.this.f21299a, "re_po_rt").b(dd.ap, 1);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
