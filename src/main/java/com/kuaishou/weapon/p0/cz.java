package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class cz {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile cz f21291b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f21292a;

    public cz(Context context) {
        this.f21292a = context;
    }

    public static cz a(Context context) {
        if (f21291b == null) {
            synchronized (cz.class) {
                try {
                    if (f21291b == null) {
                        f21291b = new cz(context);
                    }
                } finally {
                }
            }
        }
        return f21291b;
    }

    public void a(final int i7, final int i9) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cz.1
            @Override // java.lang.Runnable
            public void run() {
                long j;
                int i10;
                try {
                    h hVarA = h.a(cz.this.f21292a, "re_po_rt");
                    if (hVarA.b(dd.f21324P, 1) == 1) {
                        long jA = dd.a(cz.this.f21292a).a(dd.bj);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jB = ((long) hVarA.b(dd.f21326R, 1)) * bg.f21111s;
                        long jB2 = ((long) hVarA.b(dd.f21327S, 5)) * 60000;
                        int iB = hVarA.b(dd.f21328T, 0);
                        if (jA > 0) {
                            j = jA;
                            if (jCurrentTimeMillis - jA < ((long) WeaponHI.ii) * bg.f21111s && WeaponHI.isList != null) {
                                int hours = new Date(jCurrentTimeMillis).getHours();
                                if (WeaponHI.isList.contains("" + hours)) {
                                    return;
                                }
                            }
                        } else {
                            j = jA;
                        }
                        long j9 = jCurrentTimeMillis - j;
                        if (j9 >= jB || (((i10 = i7) == 100 && iB == 1) || i10 == 106 || (i10 != 100 && i10 > 0 && j9 >= jB2))) {
                            cn.a(cz.this.f21292a, new cj(cz.this.f21292a, i7, i9).a(ci.f21196d), ci.f21196d, true, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
