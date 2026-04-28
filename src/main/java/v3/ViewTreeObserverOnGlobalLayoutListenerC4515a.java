package v3;

import android.view.ViewTreeObserver;
import com.drake.brv.layoutmanager.HoverGridLayoutManager;

/* JADX INFO: renamed from: v3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC4515a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver f38103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HoverGridLayoutManager f38104b;

    public ViewTreeObserverOnGlobalLayoutListenerC4515a(HoverGridLayoutManager hoverGridLayoutManager, ViewTreeObserver viewTreeObserver) {
        this.f38104b = hoverGridLayoutManager;
        this.f38103a = viewTreeObserver;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f38103a.removeOnGlobalLayoutListener(this);
        HoverGridLayoutManager hoverGridLayoutManager = this.f38104b;
        int i7 = hoverGridLayoutManager.f19171f;
        if (i7 != -1) {
            hoverGridLayoutManager.scrollToPositionWithOffset(i7, hoverGridLayoutManager.f19172g);
            hoverGridLayoutManager.f19171f = -1;
            hoverGridLayoutManager.f19172g = Integer.MIN_VALUE;
        }
    }
}
