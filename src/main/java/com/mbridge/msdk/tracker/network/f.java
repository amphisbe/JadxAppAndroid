package com.mbridge.msdk.tracker.network;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class f implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f28862a;

    public class a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Handler f28863a;

        public a(Handler handler) {
            this.f28863a = handler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f28863a.post(runnable);
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t f28865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final v f28866b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f28867c;

        public b(t tVar, v vVar, Runnable runnable) {
            this.f28865a = tVar;
            this.f28866b = vVar;
            this.f28867c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f28865a.v()) {
                this.f28865a.c("canceled-at-delivery");
                return;
            }
            if (this.f28866b.a()) {
                this.f28865a.a(this.f28866b.f29002a);
            } else {
                this.f28865a.b(this.f28866b.f29004c);
            }
            if (this.f28866b.f29005d) {
                this.f28865a.a("intermediate-response");
            } else {
                this.f28865a.c("done");
            }
            Runnable runnable = this.f28867c;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public f(Handler handler) {
        this.f28862a = new a(handler);
    }

    @Override // com.mbridge.msdk.tracker.network.w
    public void a(t<?> tVar, v<?> vVar) {
        a(tVar, vVar, null);
    }

    public void a(t<?> tVar, v<?> vVar, Runnable runnable) {
        tVar.w();
        tVar.a("post-response");
        this.f28862a.execute(new b(tVar, vVar, runnable));
    }

    public f(Executor executor) {
        this.f28862a = executor;
    }

    @Override // com.mbridge.msdk.tracker.network.w
    public void a(t<?> tVar, b0 b0Var) {
        tVar.a("post-error");
        this.f28862a.execute(new b(tVar, v.a(b0Var), null));
    }
}
