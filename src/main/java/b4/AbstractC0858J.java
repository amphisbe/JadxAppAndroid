package b4;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.J, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0858J extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final PageRefreshLayout f10802r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f10803s;

    public AbstractC0858J(View view, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView) {
        super(view, 0, null);
        this.f10802r = pageRefreshLayout;
        this.f10803s = recyclerView;
    }
}
