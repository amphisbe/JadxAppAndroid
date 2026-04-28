package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public interface ItemTouchUIUtil {
    void clearView(View view);

    void onDraw(Canvas canvas, RecyclerView recyclerView, View view, float f5, float f10, int i7, boolean z3);

    void onDrawOver(Canvas canvas, RecyclerView recyclerView, View view, float f5, float f10, int i7, boolean z3);

    void onSelected(View view);
}
