package K8;

import android.animation.ValueAnimator;
import com.drake.brv.PageRefreshLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f4753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PageRefreshLayout f4755c;

    public d(PageRefreshLayout pageRefreshLayout, float f5, int i7) {
        this.f4755c = pageRefreshLayout;
        this.f4753a = f5;
        this.f4754b = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PageRefreshLayout pageRefreshLayout = this.f4755c;
        if (pageRefreshLayout.f4775B0 != M8.b.Refreshing) {
            return;
        }
        ValueAnimator valueAnimator = pageRefreshLayout.f4792K0;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            pageRefreshLayout.f4792K0.cancel();
            pageRefreshLayout.f4792K0 = null;
        }
        pageRefreshLayout.j = pageRefreshLayout.getMeasuredWidth() / 2.0f;
        pageRefreshLayout.f4853z0.G(M8.b.PullDownToRefresh);
        int i7 = pageRefreshLayout.f4823j0;
        float f5 = i7 == 0 ? pageRefreshLayout.f4837r0 : i7;
        float f10 = this.f4753a;
        if (f10 < 10.0f) {
            f10 *= f5;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(pageRefreshLayout.f4807b, (int) f10);
        pageRefreshLayout.f4792K0 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(this.f4754b);
        pageRefreshLayout.f4792K0.setInterpolator(new Q8.b());
        pageRefreshLayout.f4792K0.addUpdateListener(new I5.b(this, 2));
        pageRefreshLayout.f4792K0.addListener(new G5.a(this, 4));
        pageRefreshLayout.f4792K0.start();
    }
}
