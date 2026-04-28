package b4;

import android.view.View;
import android.widget.ImageView;
import com.drake.statelayout.StateLayout;
import com.hjq.shape.layout.ShapeRecyclerView;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0879d1 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11176r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeTextView f11177s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ShapeRecyclerView f11178t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final StateLayout f11179u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ShapeTextView f11180v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public u4.e f11181w;

    public AbstractC0879d1(View view, ImageView imageView, ShapeTextView shapeTextView, ShapeRecyclerView shapeRecyclerView, StateLayout stateLayout, ShapeTextView shapeTextView2) {
        super(view, 0, null);
        this.f11176r = imageView;
        this.f11177s = shapeTextView;
        this.f11178t = shapeRecyclerView;
        this.f11179u = stateLayout;
        this.f11180v = shapeTextView2;
    }

    public abstract void B(u4.e eVar);
}
