package t8;

import Za.O;
import androidx.view.Lifecycle;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f37472a;

    public c(f fVar) {
        this.f37472a = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        S3.b bVar;
        f fVar = this.f37472a;
        fVar.f37479e = 1;
        fVar.k.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        fVar.o();
        O o9 = fVar.f37475a;
        if (o9 != null && (bVar = (S3.b) o9.f8952g) != null) {
            switch (bVar.f7258a) {
                case 0:
                    bVar.f7261d.invoke(fVar);
                    break;
                default:
                    bVar.f7261d.invoke(fVar);
                    break;
            }
        }
        if (fVar.getHostWindow() == null || w8.a.d(fVar.getHostWindow()) <= 0 || fVar.f37483i) {
            return;
        }
        w8.a.f38589w = w8.a.d(fVar.getHostWindow());
        fVar.post(new RunnableC4445a(fVar, 3));
    }
}
