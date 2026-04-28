package com.mbridge.msdk.foundation.same.net.wrapper;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.tracker.network.b0;
import com.mbridge.msdk.tracker.network.j;
import com.mbridge.msdk.tracker.network.q;
import com.mbridge.msdk.tracker.network.v;

/* JADX INFO: loaded from: classes3.dex */
public class i<T> implements j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.foundation.same.net.b<T> f25670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f25671b = new Handler(Looper.getMainLooper());

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f25672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f25673b;

        public a(v vVar, q qVar) {
            this.f25672a = vVar;
            this.f25673b = qVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (i.this.f25670a != null) {
                    i.this.f25670a.onSuccess(i.this.a(this.f25672a, this.f25673b));
                }
            } catch (Exception e2) {
                p0.b("MBridgeRequestListenerWrapper", "onResponseSuccess error", e2);
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f25675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f25676b;

        public b(v vVar, q qVar) {
            this.f25675a = vVar;
            this.f25676b = qVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (i.this.f25670a != null) {
                    i.this.f25670a.onError(i.this.a(this.f25675a.f29004c, this.f25676b));
                }
            } catch (Exception e2) {
                p0.b("MBridgeRequestListenerWrapper", "onResponseError error", e2);
            }
        }
    }

    public i(com.mbridge.msdk.foundation.same.net.b<T> bVar) {
        this.f25670a = bVar;
    }

    @Override // com.mbridge.msdk.tracker.network.j
    public void b(com.mbridge.msdk.tracker.network.h<T> hVar, v<T> vVar, q qVar) {
        p0.a("MBridgeRequestListenerWrapper", "onResponseError: " + vVar.f29004c.a() + " " + vVar.f29004c.getMessage());
        this.f25671b.post(new b(vVar, qVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.net.e a(v<T> vVar, q qVar) {
        if (vVar == null) {
            return null;
        }
        return com.mbridge.msdk.foundation.same.net.e.a(vVar.f29002a, new com.mbridge.msdk.foundation.same.net.toolbox.a(qVar.f28929a, qVar.f28930b, qVar.f28932d));
    }

    @Override // com.mbridge.msdk.tracker.network.j
    public void a(com.mbridge.msdk.tracker.network.h<T> hVar, v<T> vVar, q qVar) {
        p0.a("MBridgeRequestListenerWrapper", "onResponseSuccess: " + vVar.f29002a);
        this.f25671b.post(new a(vVar, qVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.net.exception.a a(b0 b0Var, q qVar) {
        com.mbridge.msdk.foundation.same.net.toolbox.a aVar;
        if (b0Var == null) {
            return null;
        }
        if (qVar != null) {
            aVar = new com.mbridge.msdk.foundation.same.net.toolbox.a(qVar.f28929a, qVar.f28930b, qVar.f28932d);
        } else {
            aVar = new com.mbridge.msdk.foundation.same.net.toolbox.a(0, null, null);
        }
        if (b0Var.a() == 0) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(2, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 1) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(6, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 2) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(8, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 4) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(880041, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 5) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(8, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 6) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(15, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 7) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(7, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 8) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(10, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 9) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(4, aVar, b0Var.getMessage());
        }
        return new com.mbridge.msdk.foundation.same.net.exception.a(2, aVar, b0Var.getMessage());
    }
}
