package com.kuaishou.weapon.p0;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class dc {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile dc f21306b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f21307a;

    public dc(Context context) {
        this.f21307a = context;
    }

    public static dc a(Context context) {
        if (f21306b == null) {
            synchronized (dc.class) {
                try {
                    if (f21306b == null) {
                        f21306b = new dc(context);
                    }
                } finally {
                }
            }
        }
        return f21306b;
    }

    public void a(final int i7) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.dc.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    h hVarA = h.a(dc.this.f21307a, "re_po_rt");
                    if (hVarA.b(dd.f21311B, 0) == 1) {
                        long jA = dd.a(dc.this.f21307a).a(dd.bn);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - jA >= ((long) hVarA.b(dd.f21314E, 2)) * bg.f21111s || i7 == 106) {
                            try {
                                String strA = new cm(dc.this.f21307a).a(ci.f21201i);
                                int iIntValue = Integer.valueOf(ci.f21201i).intValue();
                                if (strA != null && strA.length() > 10) {
                                    new ba(dc.this.f21307a, strA, iIntValue).a("1000");
                                }
                            } catch (Throwable unused) {
                            }
                            dd.a(dc.this.f21307a).a(dd.bn, jCurrentTimeMillis);
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
        });
    }
}
