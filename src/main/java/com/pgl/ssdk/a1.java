package com.pgl.ssdk;

import android.os.HandlerThread;
import com.pgl.ssdk.e1;

/* JADX INFO: loaded from: classes3.dex */
public class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d1<b1> f30590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e1 f30591b;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a1 f30592a = new a1();
    }

    public static a1 a() {
        return b.f30592a;
    }

    public e1 b() {
        if (this.f30591b == null) {
            synchronized (a1.class) {
                try {
                    if (this.f30591b == null) {
                        this.f30591b = a("ssdk_net_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f30591b;
    }

    public e1 c() {
        if (this.f30591b == null) {
            synchronized (a1.class) {
                try {
                    if (this.f30591b == null) {
                        this.f30591b = a("ssdk_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f30591b;
    }

    private a1() {
        this.f30590a = d1.a(2);
    }

    public e1 a(String str) {
        return b(null, str);
    }

    private b1 a(e1.a aVar, String str) {
        try {
            HandlerThread handlerThread = new HandlerThread(str);
            handlerThread.start();
            return new b1(handlerThread, aVar);
        } catch (Throwable unused) {
            return null;
        }
    }

    public e1 b(e1.a aVar, String str) {
        b1 b1Var = (b1) this.f30590a.a();
        if (b1Var != null) {
            b1Var.a(aVar);
            b1Var.a(str);
            return b1Var;
        }
        return a(aVar, str);
    }
}
