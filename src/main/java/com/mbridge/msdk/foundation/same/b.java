package com.mbridge.msdk.foundation.same;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile b f25499b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f25500a = null;

    private b() {
    }

    public static b b() {
        if (f25499b == null) {
            synchronized (b.class) {
                try {
                    if (f25499b == null) {
                        f25499b = new b();
                    }
                } finally {
                }
            }
        }
        return f25499b;
    }

    public Boolean a() {
        return this.f25500a;
    }
}
