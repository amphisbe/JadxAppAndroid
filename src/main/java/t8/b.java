package t8;

import Za.O;
import android.os.Handler;
import androidx.view.Lifecycle;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f37471a;

    public b(f fVar) {
        this.f37471a = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        S3.b bVar;
        f fVar = this.f37471a;
        if (fVar.getHostWindow() == null) {
            return;
        }
        O o9 = fVar.f37475a;
        if (o9 != null && (bVar = (S3.b) o9.f8952g) != null) {
            switch (bVar.f7258a) {
                case 0:
                    bVar.f7260c.invoke(fVar);
                    break;
                default:
                    bVar.f7260c.invoke(fVar);
                    break;
            }
        }
        fVar.k.handleLifecycleEvent(Lifecycle.Event.ON_START);
        fVar.j();
        fVar.getPopupContentView().setAlpha(1.0f);
        fVar.f37476b = null;
        fVar.f37476b = fVar.getPopupAnimator();
        O o10 = fVar.f37475a;
        if (o10 != null && ((Boolean) o10.f8951f).booleanValue()) {
            fVar.f37477c.c();
        }
        s8.b bVar2 = fVar.f37476b;
        if (bVar2 != null) {
            bVar2.c();
        }
        fVar.i();
        Handler handler = fVar.j;
        c cVar = fVar.f37486n;
        handler.removeCallbacks(cVar);
        handler.postDelayed(cVar, fVar.getAnimationDuration());
    }
}
