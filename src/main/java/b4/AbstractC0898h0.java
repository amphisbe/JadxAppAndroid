package b4;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.drake.brv.PageRefreshLayout;
import com.hjq.bar.TitleBar;
import com.hjq.shape.layout.ShapeRecyclerView;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0898h0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final LinearLayout f11267r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f11268s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final PageRefreshLayout f11269t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ShapeTextView f11270u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ShapeRecyclerView f11271v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ShapeTextView f11272w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TitleBar f11273x;

    public AbstractC0898h0(View view, LinearLayout linearLayout, TextView textView, PageRefreshLayout pageRefreshLayout, ShapeTextView shapeTextView, ShapeRecyclerView shapeRecyclerView, ShapeTextView shapeTextView2, TitleBar titleBar) {
        super(view, 0, null);
        this.f11267r = linearLayout;
        this.f11268s = textView;
        this.f11269t = pageRefreshLayout;
        this.f11270u = shapeTextView;
        this.f11271v = shapeRecyclerView;
        this.f11272w = shapeTextView2;
        this.f11273x = titleBar;
    }
}
