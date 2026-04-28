package com.apm.insight.a;

import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.b.i;
import com.apm.insight.runtime.m;

/* JADX INFO: loaded from: classes.dex */
public class a implements ICrashCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f12815d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile String f12816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile i.a f12817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile i.a f12818c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f12819e = false;

    private a() {
    }

    public static a a() {
        if (f12815d == null) {
            synchronized (a.class) {
                try {
                    if (f12815d == null) {
                        f12815d = new a();
                    }
                } finally {
                }
            }
        }
        return f12815d;
    }

    @Override // com.apm.insight.ICrashCallback
    public void onCrash(CrashType crashType, String str, Thread thread) {
        crashType.equals(CrashType.NATIVE);
    }

    public final void a(String str, i.a aVar, i.a aVar2) {
        this.f12816a = str;
        this.f12817b = aVar;
        this.f12818c = aVar2;
        if (this.f12819e) {
            return;
        }
        this.f12819e = true;
        m.a().a(new Runnable() { // from class: com.apm.insight.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }
}
