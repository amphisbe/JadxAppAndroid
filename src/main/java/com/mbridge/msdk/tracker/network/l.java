package com.mbridge.msdk.tracker.network;

/* JADX INFO: loaded from: classes3.dex */
public class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile l f28878b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u f28879a;

    private l() {
    }

    public static l a() {
        if (f28878b == null) {
            synchronized (l.class) {
                try {
                    if (f28878b == null) {
                        f28878b = new l();
                    }
                } finally {
                }
            }
        }
        return f28878b;
    }

    public u b() {
        if (this.f28879a == null) {
            u uVarA = com.mbridge.msdk.tracker.network.toolbox.o.a(new com.mbridge.msdk.tracker.network.toolbox.b(new com.mbridge.msdk.tracker.network.toolbox.m()), null, 10, new com.mbridge.msdk.tracker.network.toolbox.l());
            this.f28879a = uVarA;
            uVarA.b();
        }
        return this.f28879a;
    }
}
