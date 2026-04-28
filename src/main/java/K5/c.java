package K5;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.formal.shortsky.R;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f4707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f4708b;

    public c() {
        Paint paint = new Paint();
        this.f4707a = paint;
        this.f4708b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDrawOver(canvas, recyclerView, state);
        Paint paint = this.f4707a;
        paint.setStrokeWidth(recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width));
        Iterator it = this.f4708b.iterator();
        while (it.hasNext()) {
            ((h) it.next()).getClass();
            paint.setColor(E.a.c(0.0f, -65281, -16776961));
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).k()) {
                canvas.drawLine(0.0f, ((CarouselLayoutManager) recyclerView.getLayoutManager()).f20173b.e(), 0.0f, ((CarouselLayoutManager) recyclerView.getLayoutManager()).f20173b.a(), paint);
            } else {
                canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).f20173b.b(), 0.0f, ((CarouselLayoutManager) recyclerView.getLayoutManager()).f20173b.c(), 0.0f, paint);
            }
        }
    }
}
