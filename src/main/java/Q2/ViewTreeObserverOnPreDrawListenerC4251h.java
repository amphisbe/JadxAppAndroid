package q2;

import android.view.ViewTreeObserver;
import ob.C4155k;

/* JADX INFO: renamed from: q2.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC4251h implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f36175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4248e f36176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver f36177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4155k f36178d;

    public ViewTreeObserverOnPreDrawListenerC4251h(C4248e c4248e, ViewTreeObserver viewTreeObserver, C4155k c4155k) {
        this.f36176b = c4248e;
        this.f36177c = viewTreeObserver;
        this.f36178d = c4155k;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        C4248e c4248e = this.f36176b;
        C4249f c4249fC = c4248e.c();
        if (c4249fC != null) {
            ViewTreeObserver viewTreeObserver = this.f36177c;
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            } else {
                c4248e.f36170a.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            if (!this.f36175a) {
                this.f36175a = true;
                this.f36178d.resumeWith(c4249fC);
            }
        }
        return true;
    }
}
