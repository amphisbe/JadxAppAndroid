package b4;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import e4.C3368p;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0888f0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final PageRefreshLayout f11221r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f11222s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C3368p f11223t;

    public AbstractC0888f0(View view, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView) {
        super(view, 1, null);
        this.f11221r = pageRefreshLayout;
        this.f11222s = recyclerView;
    }
}
