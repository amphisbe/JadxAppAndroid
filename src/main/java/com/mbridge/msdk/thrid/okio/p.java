package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    static o f28770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static long f28771b;

    private p() {
    }

    public static o a() {
        synchronized (p.class) {
            try {
                o oVar = f28770a;
                if (oVar == null) {
                    return new o();
                }
                f28770a = oVar.f28768f;
                oVar.f28768f = null;
                f28771b -= 8192;
                return oVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(o oVar) {
        if (oVar.f28768f == null && oVar.f28769g == null) {
            if (oVar.f28766d) {
                return;
            }
            synchronized (p.class) {
                try {
                    long j = f28771b + 8192;
                    if (j > 65536) {
                        return;
                    }
                    f28771b = j;
                    oVar.f28768f = f28770a;
                    oVar.f28765c = 0;
                    oVar.f28764b = 0;
                    f28770a = oVar;
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalArgumentException();
    }
}
