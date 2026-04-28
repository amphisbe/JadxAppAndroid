package com.apm.insight.b;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Printer;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile boolean f12919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Printer f12920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final CopyOnWriteArrayList<e> f12921c = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile boolean f12922d = false;

    public interface a {
        String a();

        String b();

        String c();
    }

    public static void a() {
        if (f12919a) {
            return;
        }
        f12919a = true;
        f12920b = new Printer() { // from class: com.apm.insight.b.h.1
            @Override // android.util.Printer
            public final void println(String str) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (str.charAt(0) == '>') {
                    h.a(true, str);
                } else if (str.charAt(0) == '<') {
                    h.a(false, str);
                }
            }
        };
        i.a();
        i.a(f12920b);
    }

    public static void a(e eVar) {
        CopyOnWriteArrayList<e> copyOnWriteArrayList = f12921c;
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(eVar);
        }
    }

    public static void a(boolean z3, String str) {
        e.f12867a = System.nanoTime() / 1000000;
        e.f12868b = SystemClock.currentThreadTimeMillis();
        CopyOnWriteArrayList<e> copyOnWriteArrayList = f12921c;
        for (int i7 = 0; i7 < copyOnWriteArrayList.size(); i7++) {
            e eVar = copyOnWriteArrayList.get(i7);
            if (eVar == null || !eVar.a()) {
                if (!z3 && eVar.f12869c) {
                    eVar.b("");
                }
            } else if (z3) {
                if (!eVar.f12869c) {
                    eVar.a(str);
                }
            } else if (eVar.f12869c) {
                eVar.b(str);
            }
        }
    }
}
