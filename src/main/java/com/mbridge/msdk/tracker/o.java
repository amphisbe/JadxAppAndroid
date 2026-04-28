package com.mbridge.msdk.tracker;

import android.util.Log;
import com.mbridge.msdk.tracker.network.b0;
import com.mbridge.msdk.tracker.network.t;
import com.mbridge.msdk.tracker.network.v;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f29006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f29008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w f29009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f29010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.tracker.network.u f29011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f29012g;

    public class a implements ThreadFactory {
        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "MBridgeReportResponseThread");
        }
    }

    public static final class b implements v.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f29014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t f29015b;

        public b(r rVar, t tVar) {
            this.f29014a = rVar;
            this.f29015b = tVar;
        }

        @Override // com.mbridge.msdk.tracker.network.v.a
        public void a(b0 b0Var) {
            int iA;
            int iB;
            String message;
            if (y.a(this.f29014a)) {
                if (b0Var != null) {
                    try {
                        iA = b0Var.a();
                        iB = b0Var.b();
                        message = b0Var.getMessage();
                    } catch (Exception e2) {
                        if (com.mbridge.msdk.tracker.a.f28793a) {
                            Log.e("TrackManager", "onErrorResponse error", e2);
                            return;
                        }
                        return;
                    }
                } else {
                    message = "";
                    iA = 0;
                    iB = 0;
                }
                this.f29014a.a(this.f29015b, 0, "volleyError:" + iA + ",responseCode:" + iB + ",errorMessage:" + message);
            }
        }
    }

    public static final class c implements v.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f29016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t f29017b;

        public c(r rVar, t tVar) {
            this.f29016a = rVar;
            this.f29017b = tVar;
        }

        @Override // com.mbridge.msdk.tracker.network.v.b
        public void a(Object obj) {
            if (y.a(this.f29016a)) {
                try {
                    this.f29016a.a(this.f29017b);
                } catch (Exception e2) {
                    if (com.mbridge.msdk.tracker.a.f28793a) {
                        Log.e("TrackManager", "onResponse error", e2);
                    }
                }
            }
        }
    }

    public o(int i7, p pVar, w wVar, int i9) {
        this.f29007b = i7;
        this.f29008c = pVar;
        this.f29009d = wVar;
        this.f29010e = i9;
        this.f29012g = new ThreadPoolExecutor(i7, i7, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a(), new ThreadPoolExecutor.DiscardPolicy());
    }

    public void a(r rVar) {
        this.f29006a = rVar;
    }

    public void b(t tVar, Map<String, String> map, boolean z3) {
        if (y.b(map)) {
            r rVar = this.f29006a;
            if (rVar != null) {
                try {
                    rVar.a(tVar, 0, "params is null");
                    return;
                } catch (Exception e2) {
                    if (com.mbridge.msdk.tracker.a.f28793a) {
                        Log.e("TrackManager", "send error", e2);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        try {
            a();
            this.f29011f.a(a(tVar, map, z3));
        } catch (Exception e10) {
            if (com.mbridge.msdk.tracker.a.f28793a) {
                Log.e("TrackManager", "send error", e10);
            }
            if (y.a(this.f29006a)) {
                this.f29006a.a(tVar, 0, e10.getMessage());
            }
        }
    }

    private v<Object> a(t tVar, Map<String, String> map, boolean z3) {
        v<Object> vVar = this.f29010e == 1 ? new v<>(this.f29008c.c(), 1, this.f29008c.a()) : new v<>(this.f29008c.c(), 1);
        vVar.a(map);
        vVar.a(false);
        vVar.c(true);
        vVar.b(true);
        vVar.a(this.f29009d);
        vVar.a(z3 ? t.a.HIGH : t.a.NORMAL);
        vVar.a((v.b<Object>) new c(this.f29006a, tVar));
        vVar.a((v.a) new b(this.f29006a, tVar));
        return vVar;
    }

    private void a() {
        if (y.a(this.f29011f)) {
            return;
        }
        com.mbridge.msdk.tracker.network.u uVarA = com.mbridge.msdk.tracker.network.toolbox.o.a(new com.mbridge.msdk.tracker.network.toolbox.b(this.f29008c.b()), new com.mbridge.msdk.tracker.network.f(this.f29012g), this.f29007b, null);
        this.f29011f = uVarA;
        uVarA.b();
    }
}
