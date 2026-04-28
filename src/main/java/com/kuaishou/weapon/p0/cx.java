package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class cx {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile cx f21278b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f21279a;

    public cx(Context context) {
        this.f21279a = context;
    }

    public static cx a(Context context) {
        if (f21278b == null) {
            synchronized (cx.class) {
                try {
                    if (f21278b == null) {
                        f21278b = new cx(context);
                    }
                } finally {
                }
            }
        }
        return f21278b;
    }

    public void a(final int i7) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cx.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    h hVarA = h.a(cx.this.f21279a, "re_po_rt");
                    if (hVarA.b(dd.f21316G, 1) == 1) {
                        long jA = dd.a(cx.this.f21279a).a(dd.bm);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jB = ((long) hVarA.b(dd.f21317I, 12)) * bg.f21111s;
                        if (jA > 0 && jCurrentTimeMillis - jA < ((long) WeaponHI.ii) * bg.f21111s && WeaponHI.isList != null) {
                            int hours = new Date(jCurrentTimeMillis).getHours();
                            if (WeaponHI.isList.contains("" + hours)) {
                                return;
                            }
                        }
                        if (jCurrentTimeMillis - jA >= jB || i7 == 106) {
                            cn.a(cx.this.f21279a, new ch(cx.this.f21279a).a(ci.f21200h), ci.f21200h, true, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
