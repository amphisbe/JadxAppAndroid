package com.apm.insight.runtime;

import android.os.SystemClock;
import android.util.Printer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static i f13291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f13292b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Printer> f13293c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<Printer> f13294d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f13295e = false;

    static {
        new Printer() { // from class: com.apm.insight.runtime.i.1
            @Override // android.util.Printer
            public final void println(String str) {
                if (str == null) {
                    return;
                }
                if (str.charAt(0) == '>') {
                    i.a().a(str);
                } else if (str.charAt(0) == '<') {
                    i.a().b(str);
                }
                i.c();
            }
        };
    }

    private i() {
    }

    public static i a() {
        if (f13291a == null) {
            synchronized (i.class) {
                try {
                    if (f13291a == null) {
                        f13291a = new i();
                    }
                } finally {
                }
            }
        }
        return f13291a;
    }

    public static /* synthetic */ Printer c() {
        return null;
    }

    public final boolean b() {
        return this.f13292b != -1 && SystemClock.uptimeMillis() - this.f13292b > 5000;
    }

    public final void b(String str) {
        this.f13292b = SystemClock.uptimeMillis();
        try {
            a(this.f13294d, str);
        } catch (Exception e2) {
            com.apm.insight.a.b((Throwable) e2);
        }
    }

    public final void a(String str) {
        this.f13292b = -1L;
        try {
            a(this.f13293c, str);
        } catch (Exception e2) {
            com.apm.insight.a.a((Throwable) e2);
        }
    }

    private static void a(List<? extends Printer> list, String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                Printer printer = list.get(i7);
                if (printer == null) {
                    return;
                }
                printer.println(str);
            }
        } catch (Throwable th) {
            com.apm.insight.a.a(th);
        }
    }
}
