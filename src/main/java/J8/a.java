package J8;

import android.graphics.drawable.ShapeDrawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends ImageView {
    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i7);
        }
    }
}
