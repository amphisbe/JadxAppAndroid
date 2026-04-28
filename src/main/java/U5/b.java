package U5;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f7774b;

    public /* synthetic */ b(d dVar, int i7) {
        this.f7773a = i7;
        this.f7774b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7773a) {
            case 0:
                d dVar = this.f7774b;
                if (dVar.f7781d > 0) {
                    SystemClock.uptimeMillis();
                }
                dVar.setVisibility(0);
                break;
            default:
                d dVar2 = this.f7774b;
                ((m) dVar2.getCurrentDrawable()).c(false, false, true);
                if ((dVar2.getProgressDrawable() == null || !dVar2.getProgressDrawable().isVisible()) && (dVar2.getIndeterminateDrawable() == null || !dVar2.getIndeterminateDrawable().isVisible())) {
                    dVar2.setVisibility(4);
                }
                dVar2.getClass();
                break;
        }
    }
}
