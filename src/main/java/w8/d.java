package w8;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f38595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f38596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f38597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f38598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f38599e;

    public /* synthetic */ d(ViewGroup viewGroup, int i7, int i9, int i10, int i11) {
        this.f38595a = viewGroup;
        this.f38596b = i7;
        this.f38597c = i9;
        this.f38598d = i10;
        this.f38599e = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup = this.f38595a;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
        int measuredWidth = viewGroup.getMeasuredWidth();
        int i7 = this.f38596b;
        int i9 = this.f38597c;
        if (i7 > 0) {
            if (measuredWidth > i7) {
                layoutParams.width = Math.min(measuredWidth, i7);
            }
            if (layoutParams2.width == -1) {
                int iMin = Math.min(measuredWidth, i7);
                layoutParams2.width = iMin;
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    layoutParams2.width = (iMin - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
                }
            }
            if (i9 > 0) {
                layoutParams.width = Math.min(i9, i7);
                layoutParams2.width = Math.min(i9, i7);
            }
        } else if (i9 > 0) {
            layoutParams.width = i9;
            layoutParams2.width = i9;
        }
        int i10 = this.f38598d;
        int i11 = this.f38599e;
        if (i10 > 0) {
            int measuredHeight = viewGroup.getMeasuredHeight();
            if (measuredHeight > i10) {
                layoutParams.height = Math.min(measuredHeight, i10);
            }
            if (i11 > 0) {
                layoutParams.height = Math.min(i11, i10);
                layoutParams2.height = Math.min(i11, i10);
            }
        } else if (i11 > 0) {
            layoutParams.height = i11;
            layoutParams2.height = i11;
        }
        childAt.setLayoutParams(layoutParams2);
        viewGroup.setLayoutParams(layoutParams);
        viewGroup.post(new H4.a(22));
    }
}
