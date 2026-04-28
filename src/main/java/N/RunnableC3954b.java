package n;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: renamed from: n.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3954b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f34671b;

    public /* synthetic */ RunnableC3954b(ActionBarOverlayLayout actionBarOverlayLayout, int i7) {
        this.f34670a = i7;
        this.f34671b = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f34670a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f34671b;
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.f9282w = actionBarOverlayLayout.f9265d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f9283x);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f34671b;
                actionBarOverlayLayout2.h();
                actionBarOverlayLayout2.f9282w = actionBarOverlayLayout2.f9265d.animate().translationY(-actionBarOverlayLayout2.f9265d.getHeight()).setListener(actionBarOverlayLayout2.f9283x);
                break;
        }
    }
}
