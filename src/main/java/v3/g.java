package v3;

import android.view.ViewTreeObserver;
import com.drake.brv.layoutmanager.HoverStaggeredGridLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver f38115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HoverStaggeredGridLayoutManager f38116b;

    public g(HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager, ViewTreeObserver viewTreeObserver) {
        this.f38116b = hoverStaggeredGridLayoutManager;
        this.f38115a = viewTreeObserver;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f38115a.removeOnGlobalLayoutListener(this);
        HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = this.f38116b;
        int i7 = hoverStaggeredGridLayoutManager.f19188f;
        if (i7 != -1) {
            hoverStaggeredGridLayoutManager.scrollToPositionWithOffset(i7, hoverStaggeredGridLayoutManager.f19189g);
            hoverStaggeredGridLayoutManager.f19188f = -1;
            hoverStaggeredGridLayoutManager.f19189g = Integer.MIN_VALUE;
        }
    }
}
