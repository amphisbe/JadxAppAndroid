package androidx.recyclerview.widget;

import M.AbstractC0561e0;
import M.S;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class ItemTouchUIUtilImpl implements ItemTouchUIUtil {
    static final ItemTouchUIUtil INSTANCE = new ItemTouchUIUtilImpl();

    private static float findMaxElevation(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float f5 = 0.0f;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = recyclerView.getChildAt(i7);
            if (childAt != view) {
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                float fI = S.i(childAt);
                if (fI > f5) {
                    f5 = fI;
                }
            }
        }
        return f5;
    }

    @Override // androidx.recyclerview.widget.ItemTouchUIUtil
    public void clearView(View view) {
        int i7 = R.id.item_touch_helper_previous_elevation;
        Object tag = view.getTag(i7);
        if (tag instanceof Float) {
            float fFloatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            S.s(view, fFloatValue);
        }
        view.setTag(i7, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // androidx.recyclerview.widget.ItemTouchUIUtil
    public void onDraw(Canvas canvas, RecyclerView recyclerView, View view, float f5, float f10, int i7, boolean z3) {
        if (z3) {
            int i9 = R.id.item_touch_helper_previous_elevation;
            if (view.getTag(i9) == null) {
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                Float fValueOf = Float.valueOf(S.i(view));
                S.s(view, findMaxElevation(recyclerView, view) + 1.0f);
                view.setTag(i9, fValueOf);
            }
        }
        view.setTranslationX(f5);
        view.setTranslationY(f10);
    }

    @Override // androidx.recyclerview.widget.ItemTouchUIUtil
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, View view, float f5, float f10, int i7, boolean z3) {
    }

    @Override // androidx.recyclerview.widget.ItemTouchUIUtil
    public void onSelected(View view) {
    }
}
