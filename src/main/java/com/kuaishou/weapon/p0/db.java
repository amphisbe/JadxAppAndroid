package com.kuaishou.weapon.p0;

import android.content.Context;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class db {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile db f21302b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f21303a;

    public db(Context context) {
        this.f21303a = context;
    }

    public static db a(Context context) {
        if (f21302b == null) {
            synchronized (db.class) {
                try {
                    if (f21302b == null) {
                        f21302b = new db(context);
                    }
                } finally {
                }
            }
        }
        return f21302b;
    }

    public void a(final int i7) {
        n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.db.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    h hVarA = h.a(db.this.f21303a, "re_po_rt");
                    if (hVarA.b(dd.aC, 1) == 1) {
                        long jA = dd.a(db.this.f21303a).a();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jB = ((long) hVarA.b(dd.aE, 8)) * bg.f21111s;
                        if (jA > 0 && jCurrentTimeMillis - jA < ((long) WeaponHI.ii) * bg.f21111s && WeaponHI.isList != null) {
                            int hours = new Date(jCurrentTimeMillis).getHours();
                            if (WeaponHI.isList.contains("" + hours)) {
                                return;
                            }
                        }
                        if (jCurrentTimeMillis - jA >= jB || i7 == 106) {
                            cn.a(db.this.f21303a, new cl(db.this.f21303a, i7).a(ci.f21195c), ci.f21195c, true, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
