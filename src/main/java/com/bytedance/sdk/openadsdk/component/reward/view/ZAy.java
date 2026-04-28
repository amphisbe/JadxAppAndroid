package com.bytedance.sdk.openadsdk.component.reward.view;

import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends SnapHelper {
    private RecyclerView JXf;
    private OrientationHelper ZAy;
    private OrientationHelper ed;

    private OrientationHelper ed(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.ed;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.ed = OrientationHelper.createHorizontalHelper(layoutManager);
        }
        return this.ed;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public void attachToRecyclerView(RecyclerView recyclerView) throws IllegalStateException {
        this.JXf = recyclerView;
        super.attachToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = {0, 0};
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = ZAy(view, ed(layoutManager));
        } else if (layoutManager.canScrollVertically()) {
            iArr[1] = ZAy(view, ZAy(layoutManager));
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public RecyclerView.SmoothScroller createScroller(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) {
            return new LinearSmoothScroller(this.JXf.getContext()) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ZAy.1
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public int calculateTimeForScrolling(int i7) {
                    return Math.min(100, super.calculateTimeForScrolling(i7));
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                public void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                    ZAy zAy = ZAy.this;
                    int[] iArrCalculateDistanceToFinalSnap = zAy.calculateDistanceToFinalSnap(zAy.JXf.getLayoutManager(), view);
                    int i7 = iArrCalculateDistanceToFinalSnap[0];
                    int i9 = iArrCalculateDistanceToFinalSnap[1];
                    int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i7), Math.abs(i9)));
                    if (iCalculateTimeForDeceleration > 0) {
                        action.update(i7, i9, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
                    }
                }
            };
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        if (linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1) {
            return null;
        }
        OrientationHelper orientationHelperZAy = ZAy(layoutManager);
        int i7 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = linearLayoutManager.getChildAt(i9);
            int iAbs = Math.abs(orientationHelperZAy.getDecoratedStart(childAt));
            if (iAbs < i7) {
                view = childAt;
                i7 = iAbs;
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i7, int i9) {
        View viewFindSnapView = findSnapView(layoutManager);
        int i10 = -1;
        if (viewFindSnapView == null) {
            return -1;
        }
        int position = layoutManager.getPosition(viewFindSnapView);
        if (layoutManager.canScrollVertically()) {
            i10 = i9 < 0 ? position - 1 : position + 1;
        }
        return Math.min(layoutManager.getItemCount() - 1, Math.max(i10, 0));
    }

    private int ZAy(View view, OrientationHelper orientationHelper) {
        int decoratedStart = orientationHelper.getDecoratedStart(view);
        return decoratedStart >= orientationHelper.getStartAfterPadding() / 2 ? decoratedStart - orientationHelper.getStartAfterPadding() : decoratedStart;
    }

    private OrientationHelper ZAy(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.ZAy;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.ZAy = OrientationHelper.createVerticalHelper(layoutManager);
        }
        return this.ZAy;
    }
}
