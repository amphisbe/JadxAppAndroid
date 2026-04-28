package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class cv {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile cv f21268b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f21269a;

    public cv(Context context) {
        this.f21269a = context;
    }

    public static cv a(Context context) {
        if (f21268b == null) {
            synchronized (cv.class) {
                try {
                    if (f21268b == null) {
                        f21268b = new cv(context);
                    }
                } finally {
                }
            }
        }
        return f21268b;
    }

    public void a(final int i7) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cv.1
            @Override // java.lang.Runnable
            public void run() {
                int i9;
                try {
                    h hVarA = h.a(cv.this.f21269a, "re_po_rt");
                    if (hVarA.b(dd.f21362y, 0) == 1) {
                        long jA = dd.a(cv.this.f21269a).a(dd.bh);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jB = ((long) hVarA.b(dd.f21363z, 8)) * bg.f21111s;
                        int iB = hVarA.b(dd.f21354q, 0);
                        if (jA > 0 && jCurrentTimeMillis - jA < ((long) WeaponHI.ii) * bg.f21111s && WeaponHI.isList != null) {
                            int hours = new Date(jCurrentTimeMillis).getHours();
                            if (WeaponHI.isList.contains("" + hours)) {
                                return;
                            }
                        }
                        if (jCurrentTimeMillis - jA >= jB || (i9 = i7) == 106 || (i9 == 100 && iB == 1)) {
                            cn.a(cv.this.f21269a, new cf(cv.this.f21269a, i7).a(ci.f21193a), ci.f21193a, false, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
