package b4;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0869b1 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ShapeTextView f11124r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ImageView f11125s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final PageRefreshLayout f11126t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final PageRefreshLayout f11127u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RecyclerView f11128v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RecyclerView f11129w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ShapeTextView f11130x;

    public AbstractC0869b1(View view, ShapeTextView shapeTextView, ImageView imageView, PageRefreshLayout pageRefreshLayout, PageRefreshLayout pageRefreshLayout2, RecyclerView recyclerView, RecyclerView recyclerView2, ShapeTextView shapeTextView2) {
        super(view, 0, null);
        this.f11124r = shapeTextView;
        this.f11125s = imageView;
        this.f11126t = pageRefreshLayout;
        this.f11127u = pageRefreshLayout2;
        this.f11128v = recyclerView;
        this.f11129w = recyclerView2;
        this.f11130x = shapeTextView2;
    }
}
