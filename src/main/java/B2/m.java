package b2;

import android.content.Context;
import androidx.work.ListenableWorker;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f10517g = androidx.work.r.e("WorkForegroundRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c2.k f10518a = new c2.k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f10519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a2.j f10520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ListenableWorker f10521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f10522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a2.f f10523f;

    public m(Context context, a2.j jVar, ListenableWorker listenableWorker, o oVar, a2.f fVar) {
        this.f10519b = context;
        this.f10520c = jVar;
        this.f10521d = listenableWorker;
        this.f10522e = oVar;
        this.f10523f = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.f10520c.f9098q || I.b.b()) {
            this.f10518a.i(null);
            return;
        }
        c2.k kVar = new c2.k();
        a2.f fVar = this.f10523f;
        ((I.i) fVar.f9078d).execute(new RunnableC0847l(this, kVar, 0));
        kVar.addListener(new RunnableC0847l(this, kVar, 1), (I.i) fVar.f9078d);
    }
}
