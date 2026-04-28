package T3;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import i4.C3673d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends RecyclerView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PagerSnapHelper f7575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3673d f7576b;

    public z(PagerSnapHelper pagerSnapHelper, C3673d c3673d) {
        this.f7575a = pagerSnapHelper;
        this.f7576b = c3673d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i7, int i9) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i7, i9);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        View viewFindSnapView = this.f7575a.findSnapView(linearLayoutManager);
        int position = viewFindSnapView != null ? linearLayoutManager.getPosition(viewFindSnapView) : -1;
        if (position != -1) {
            this.f7576b.invoke(Integer.valueOf(position));
        }
    }
}
