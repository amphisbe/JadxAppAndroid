package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class S extends Q {
    @Override // y6.u0
    public final void H(View view, float f5) {
        view.setTransitionAlpha(f5);
    }

    @Override // androidx.transition.Q, y6.u0
    public final void I(View view, int i7) {
        view.setTransitionVisibility(i7);
    }

    @Override // androidx.transition.Q
    public final void O(View view, int i7, int i9, int i10, int i11) {
        view.setLeftTopRightBottom(i7, i9, i10, i11);
    }

    @Override // androidx.transition.Q
    public final void P(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.Q
    public final void Q(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }

    @Override // y6.u0
    public final float t(View view) {
        return view.getTransitionAlpha();
    }
}
