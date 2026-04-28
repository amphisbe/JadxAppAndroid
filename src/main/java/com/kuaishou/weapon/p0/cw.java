package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class cw {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile cw f21272b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f21273a;

    public cw(Context context) {
        this.f21273a = context;
    }

    public static cw a(Context context) {
        if (f21272b == null) {
            synchronized (cw.class) {
                try {
                    if (f21272b == null) {
                        f21272b = new cw(context);
                    }
                } finally {
                }
            }
        }
        return f21272b;
    }

    public void a(final int i7) {
        try {
            h hVarA = h.a(this.f21273a, "re_po_rt");
            final boolean zE = hVarA.e("a1_p_s_p_s");
            final boolean zE2 = hVarA.e("a1_p_s_p_s_c_b");
            if ((zE || zE2) && WeaponHI.as) {
                n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cw.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int i9;
                        try {
                            h hVarA2 = h.a(cw.this.f21273a, "re_po_rt");
                            if (hVarA2.b(dd.f21352o, 0) == 1) {
                                if (zE || zE2) {
                                    long jA = dd.a(cw.this.f21273a).a(dd.bi);
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    long jB = ((long) hVarA2.b(dd.f21353p, 8)) * bg.f21111s;
                                    int iB = hVarA2.b(dd.f21354q, 0);
                                    if (jA > 0 && jCurrentTimeMillis - jA < ((long) WeaponHI.ii) * bg.f21111s && WeaponHI.isList != null) {
                                        int hours = new Date(jCurrentTimeMillis).getHours();
                                        if (WeaponHI.isList.contains("" + hours)) {
                                            return;
                                        }
                                    }
                                    if (jCurrentTimeMillis - jA >= jB || (((i9 = i7) == 100 && iB == 1) || i9 == 106)) {
                                        cn.a(cw.this.f21273a, new cg(cw.this.f21273a, i7).a(ci.f21197e), ci.f21197e, true, true);
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }
}
