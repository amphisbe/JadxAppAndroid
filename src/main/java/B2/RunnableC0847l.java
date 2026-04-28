package b2;

import android.content.Context;
import androidx.work.ListenableWorker;
import java.util.UUID;

/* JADX INFO: renamed from: b2.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0847l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c2.k f10515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f10516c;

    public /* synthetic */ RunnableC0847l(m mVar, c2.k kVar, int i7) {
        this.f10514a = i7;
        this.f10516c = mVar;
        this.f10515b = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10514a) {
            case 0:
                this.f10515b.k(this.f10516c.f10521d.getForegroundInfoAsync());
                return;
            default:
                m mVar = this.f10516c;
                try {
                    androidx.work.k kVar = (androidx.work.k) this.f10515b.get();
                    if (kVar == null) {
                        throw new IllegalStateException("Worker was marked important (" + mVar.f10520c.f9086c + ") but did not provide ForegroundInfo");
                    }
                    androidx.work.r rVarC = androidx.work.r.c();
                    String str = m.f10517g;
                    a2.j jVar = mVar.f10520c;
                    ListenableWorker listenableWorker = mVar.f10521d;
                    rVarC.a(str, "Updating notification for " + jVar.f9086c, new Throwable[0]);
                    listenableWorker.setRunInForeground(true);
                    c2.k kVar2 = mVar.f10518a;
                    o oVar = mVar.f10522e;
                    Context context = mVar.f10519b;
                    UUID id = listenableWorker.getId();
                    oVar.getClass();
                    c2.k kVar3 = new c2.k();
                    oVar.f10529a.p(new n(oVar, kVar3, id, kVar, context));
                    kVar2.k(kVar3);
                    return;
                } catch (Throwable th) {
                    mVar.f10518a.j(th);
                    return;
                }
        }
    }
}
