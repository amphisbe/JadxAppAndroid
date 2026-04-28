package b4;

import android.view.View;
import com.drake.brv.PageRefreshLayout;
import com.hjq.bar.TitleBar;
import com.hjq.shape.layout.ShapeRecyclerView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0914l0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final PageRefreshLayout f11393r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeRecyclerView f11394s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TitleBar f11395t;

    public AbstractC0914l0(View view, PageRefreshLayout pageRefreshLayout, ShapeRecyclerView shapeRecyclerView, TitleBar titleBar) {
        super(view, 0, null);
        this.f11393r = pageRefreshLayout;
        this.f11394s = shapeRecyclerView;
        this.f11395t = titleBar;
    }
}
