package b4;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.hjq.bar.TitleBar;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class I0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ShapeLinearLayout f10786r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeView f10787s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final FrameLayout f10788t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RecyclerView f10789u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final StateLayout f10790v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TitleBar f10791w;

    public I0(View view, ShapeLinearLayout shapeLinearLayout, ShapeView shapeView, FrameLayout frameLayout, RecyclerView recyclerView, StateLayout stateLayout, TitleBar titleBar) {
        super(view, 0, null);
        this.f10786r = shapeLinearLayout;
        this.f10787s = shapeView;
        this.f10788t = frameLayout;
        this.f10789u = recyclerView;
        this.f10790v = stateLayout;
        this.f10791w = titleBar;
    }
}
