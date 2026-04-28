package b4;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x3 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11682r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeTextView f11683s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final PageRefreshLayout f11684t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RecyclerView f11685u;

    public x3(View view, ImageView imageView, ShapeTextView shapeTextView, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView) {
        super(view, 0, null);
        this.f11682r = imageView;
        this.f11683s = shapeTextView;
        this.f11684t = pageRefreshLayout;
        this.f11685u = recyclerView;
    }
}
