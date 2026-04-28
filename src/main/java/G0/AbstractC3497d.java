package g0;

import android.view.View;

/* JADX INFO: renamed from: g0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3497d {
    public int clampViewPositionHorizontal(View view, int i7, int i9) {
        return 0;
    }

    public int clampViewPositionVertical(View view, int i7, int i9) {
        return 0;
    }

    public int getOrderedChildIndex(int i7) {
        return i7;
    }

    public int getViewHorizontalDragRange(View view) {
        return 0;
    }

    public int getViewVerticalDragRange(View view) {
        return 0;
    }

    public void onEdgeDragStarted(int i7, int i9) {
    }

    public boolean onEdgeLock(int i7) {
        return false;
    }

    public void onEdgeTouched(int i7, int i9) {
    }

    public void onViewCaptured(View view, int i7) {
    }

    public void onViewDragStateChanged(int i7) {
    }

    public abstract void onViewPositionChanged(View view, int i7, int i9, int i10, int i11);

    public abstract void onViewReleased(View view, float f5, float f10);

    public abstract boolean tryCaptureView(View view, int i7);
}
