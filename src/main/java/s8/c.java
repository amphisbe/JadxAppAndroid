package s8;

import android.view.animation.OvershootInterpolator;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f37273b;

    public /* synthetic */ c(d dVar, int i7) {
        this.f37272a = i7;
        this.f37273b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37272a) {
            case 0:
                d dVar = this.f37273b;
                int iD = AbstractC4428f.d(dVar.f37271d);
                if (iD == 0) {
                    dVar.f37269b.setPivotX(r1.getMeasuredWidth() / 2.0f);
                    dVar.f37269b.setPivotY(r0.getMeasuredHeight() / 2.0f);
                    break;
                } else if (iD == 1) {
                    dVar.f37269b.setPivotX(0.0f);
                    dVar.f37269b.setPivotY(0.0f);
                    break;
                } else if (iD == 2) {
                    dVar.f37269b.setPivotX(r1.getMeasuredWidth());
                    dVar.f37269b.setPivotY(0.0f);
                    break;
                } else if (iD == 3) {
                    dVar.f37269b.setPivotX(0.0f);
                    dVar.f37269b.setPivotY(r0.getMeasuredHeight());
                    break;
                } else if (iD == 4) {
                    dVar.f37269b.setPivotX(r1.getMeasuredWidth());
                    dVar.f37269b.setPivotY(r0.getMeasuredHeight());
                    break;
                }
                break;
            default:
                this.f37273b.f37269b.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(r0.f37270c).setInterpolator(new OvershootInterpolator(1.0f)).start();
                break;
        }
    }
}
