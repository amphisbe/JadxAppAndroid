package b4;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.hjq.bar.TitleBar;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0851C extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final PageRefreshLayout f10611r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f10612s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final RecyclerView f10613t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TitleBar f10614u;

    public AbstractC0851C(View view, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView, RecyclerView recyclerView2, TitleBar titleBar) {
        super(view, 0, null);
        this.f10611r = pageRefreshLayout;
        this.f10612s = recyclerView;
        this.f10613t = recyclerView2;
        this.f10614u = titleBar;
    }
}
