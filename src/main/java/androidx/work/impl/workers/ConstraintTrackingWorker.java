package androidx.work.impl.workers;

import C1.p;
import S1.l;
import W1.b;
import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.r;
import c2.k;
import d2.InterfaceC3299a;
import j6.c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f10412f = r.e("ConstraintTrkngWrkr");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WorkerParameters f10413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f10415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f10416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ListenableWorker f10417e;

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f10413a = workerParameters;
        this.f10414b = new Object();
        this.f10415c = false;
        this.f10416d = new k();
    }

    @Override // W1.b
    public final void b(ArrayList arrayList) {
        r.c().a(f10412f, String.format("Constraints changed for %s", arrayList), new Throwable[0]);
        synchronized (this.f10414b) {
            this.f10415c = true;
        }
    }

    @Override // W1.b
    public final void f(List list) {
    }

    @Override // androidx.work.ListenableWorker
    public final InterfaceC3299a getTaskExecutor() {
        return l.b(getApplicationContext()).f7216d;
    }

    @Override // androidx.work.ListenableWorker
    public final boolean isRunInForeground() {
        ListenableWorker listenableWorker = this.f10417e;
        return listenableWorker != null && listenableWorker.isRunInForeground();
    }

    @Override // androidx.work.ListenableWorker
    public final void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.f10417e;
        if (listenableWorker == null || listenableWorker.isStopped()) {
            return;
        }
        this.f10417e.stop();
    }

    @Override // androidx.work.ListenableWorker
    public final c startWork() {
        getBackgroundExecutor().execute(new p(this, 19));
        return this.f10416d;
    }
}
