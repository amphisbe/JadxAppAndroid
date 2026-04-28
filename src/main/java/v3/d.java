package v3;

import android.view.ViewTreeObserver;
import com.drake.brv.layoutmanager.HoverLinearLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver f38109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HoverLinearLayoutManager f38110b;

    public d(HoverLinearLayoutManager hoverLinearLayoutManager, ViewTreeObserver viewTreeObserver) {
        this.f38110b = hoverLinearLayoutManager;
        this.f38109a = viewTreeObserver;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f38109a.removeOnGlobalLayoutListener(this);
        HoverLinearLayoutManager hoverLinearLayoutManager = this.f38110b;
        int i7 = hoverLinearLayoutManager.f19179f;
        if (i7 != -1) {
            hoverLinearLayoutManager.scrollToPositionWithOffset(i7, hoverLinearLayoutManager.f19180g);
            hoverLinearLayoutManager.f19179f = -1;
            hoverLinearLayoutManager.f19180g = Integer.MIN_VALUE;
        }
    }
}
