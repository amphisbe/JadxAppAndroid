package F2;

import B2.h;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import n3.C4015c;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f2905b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public z2.c f2908e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4015c f2907d = new C4015c(12);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2906c = 262144000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qc.c f2904a = new qc.c((byte) 0, 12);

    public c(File file) {
        this.f2905b = file;
    }

    @Override // F2.a
    public final void a(B2.e eVar, com.facebook.applinks.a aVar) {
        b bVar;
        z2.c cVarB;
        boolean z3;
        String strR = this.f2904a.r(eVar);
        C4015c c4015c = this.f2907d;
        synchronized (c4015c) {
            bVar = (b) ((HashMap) c4015c.f34895b).get(strR);
            if (bVar == null) {
                V6.c cVar = (V6.c) c4015c.f34896c;
                synchronized (((ArrayDeque) cVar.f7952b)) {
                    bVar = (b) ((ArrayDeque) cVar.f7952b).poll();
                }
                if (bVar == null) {
                    bVar = new b();
                }
                ((HashMap) c4015c.f34895b).put(strR, bVar);
            }
            bVar.f2903b++;
        }
        bVar.f2902a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strR + " for for Key: " + eVar);
            }
            try {
                cVarB = b();
            } catch (IOException e2) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e2);
                }
            }
            if (cVarB.h(strR) != null) {
                return;
            }
            G1.b bVarE = cVarB.e(strR);
            if (bVarE == null) {
                throw new IllegalStateException("Had two simultaneous puts for: ".concat(strR));
            }
            try {
                if (((B2.b) aVar.f19557b).k0(aVar.f19558c, bVarE.f(), (h) aVar.f19559d)) {
                    z2.c.a((z2.c) bVarE.f3230e, bVarE, true);
                    bVarE.f3227b = true;
                }
                if (!z3) {
                    try {
                        bVarE.a();
                    } catch (IOException unused) {
                    }
                }
            } finally {
                if (!bVarE.f3227b) {
                    try {
                        bVarE.a();
                    } catch (IOException unused2) {
                    }
                }
            }
        } finally {
            this.f2907d.P0(strR);
        }
    }

    public final synchronized z2.c b() {
        try {
            if (this.f2908e == null) {
                this.f2908e = z2.c.l(this.f2905b, this.f2906c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f2908e;
    }

    @Override // F2.a
    public final File h(B2.e eVar) {
        String strR = this.f2904a.r(eVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strR + " for for Key: " + eVar);
        }
        try {
            o7.h hVarH = b().h(strR);
            if (hVarH != null) {
                return ((File[]) hVarH.f35541b)[0];
            }
            return null;
        } catch (IOException e2) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e2);
            return null;
        }
    }
}
