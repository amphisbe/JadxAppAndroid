package T5;

import M.AbstractC0561e0;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import com.formal.shortsky.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f7597g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f7598h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f7599i;

    public i(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f7597g = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.f7598h = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f7599i = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    public final void a(int i7, float f5, boolean z3) {
        float interpolation = this.f7581a.getInterpolation(f5);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        View view = this.f7582b;
        boolean z7 = (Gravity.getAbsoluteGravity(i7, view.getLayoutDirection()) & 3) == 3;
        boolean z10 = z3 == z7;
        int width = view.getWidth();
        int height = view.getHeight();
        float f10 = width;
        if (f10 > 0.0f) {
            float f11 = height;
            if (f11 <= 0.0f) {
                return;
            }
            float f12 = this.f7597g / f10;
            float f13 = this.f7598h / f10;
            float f14 = this.f7599i / f11;
            if (z7) {
                f10 = 0.0f;
            }
            view.setPivotX(f10);
            if (!z10) {
                f13 = -f12;
            }
            float fA = D5.a.a(0.0f, f13, interpolation);
            float f15 = fA + 1.0f;
            view.setScaleX(f15);
            float fA2 = 1.0f - D5.a.a(0.0f, f14, interpolation);
            view.setScaleY(fA2);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    childAt.setPivotX(z7 ? childAt.getWidth() + (width - childAt.getRight()) : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f16 = z10 ? 1.0f - fA : 1.0f;
                    float f17 = fA2 != 0.0f ? (f15 / fA2) * f16 : 1.0f;
                    childAt.setScaleX(f16);
                    childAt.setScaleY(f17);
                }
            }
        }
    }
}
