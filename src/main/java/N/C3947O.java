package n;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import m.ViewTreeObserverOnGlobalLayoutListenerC3880e;

/* JADX INFO: renamed from: n.O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3947O implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC3880e f34619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3948P f34620b;

    public C3947O(C3948P c3948p, ViewTreeObserverOnGlobalLayoutListenerC3880e viewTreeObserverOnGlobalLayoutListenerC3880e) {
        this.f34620b = c3948p;
        this.f34619a = viewTreeObserverOnGlobalLayoutListenerC3880e;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f34620b.f34625G.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f34619a);
        }
    }
}
