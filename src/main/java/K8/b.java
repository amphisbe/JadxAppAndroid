package K8;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import com.drake.brv.PageRefreshLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4743a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Boolean f4745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f4746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PageRefreshLayout f4747e;

    public b(PageRefreshLayout pageRefreshLayout, int i7, Boolean bool, boolean z3) {
        this.f4747e = pageRefreshLayout;
        this.f4744b = i7;
        this.f4745c = bool;
        this.f4746d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7 = this.f4743a;
        PageRefreshLayout pageRefreshLayout = this.f4747e;
        if (i7 == 0) {
            M8.b bVar = pageRefreshLayout.f4773A0;
            M8.b bVar2 = M8.b.None;
            Boolean bool = this.f4745c;
            if (bVar == bVar2 && pageRefreshLayout.f4775B0 == M8.b.Refreshing) {
                pageRefreshLayout.f4775B0 = bVar2;
            } else {
                ValueAnimator valueAnimator = pageRefreshLayout.f4792K0;
                if (valueAnimator != null && bVar.f5801a && (bVar.f5804d || bVar == M8.b.RefreshReleased)) {
                    valueAnimator.setDuration(0L);
                    pageRefreshLayout.f4792K0.cancel();
                    pageRefreshLayout.f4792K0 = null;
                    if (pageRefreshLayout.f4853z0.h(0) == null) {
                        pageRefreshLayout.v(bVar2);
                    } else {
                        pageRefreshLayout.v(M8.b.PullDownCanceled);
                    }
                } else if (bVar == M8.b.Refreshing && pageRefreshLayout.f4843u0 != null && pageRefreshLayout.f4847w0 != null) {
                    this.f4743a = i7 + 1;
                    pageRefreshLayout.f4851y0.postDelayed(this, this.f4744b);
                    pageRefreshLayout.v(M8.b.RefreshFinish);
                    if (bool == Boolean.FALSE) {
                        pageRefreshLayout.H(false);
                    }
                }
            }
            if (bool == Boolean.TRUE) {
                pageRefreshLayout.H(true);
                return;
            }
            return;
        }
        int iE = pageRefreshLayout.f4843u0.e(pageRefreshLayout, this.f4746d);
        if (iE < Integer.MAX_VALUE) {
            if (pageRefreshLayout.f4828n || pageRefreshLayout.f4816f0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (pageRefreshLayout.f4828n) {
                    float f5 = pageRefreshLayout.k;
                    pageRefreshLayout.f4821i = f5;
                    pageRefreshLayout.f4811d = 0;
                    pageRefreshLayout.f4828n = false;
                    super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, pageRefreshLayout.j, (f5 + pageRefreshLayout.f4807b) - (pageRefreshLayout.f4805a * 2), 0));
                    super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, pageRefreshLayout.j, pageRefreshLayout.k + pageRefreshLayout.f4807b, 0));
                }
                if (pageRefreshLayout.f4816f0) {
                    pageRefreshLayout.f4814e0 = 0;
                    super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, pageRefreshLayout.j, pageRefreshLayout.k, 0));
                    pageRefreshLayout.f4816f0 = false;
                    pageRefreshLayout.f4811d = 0;
                }
            }
            int i9 = pageRefreshLayout.f4807b;
            if (i9 <= 0) {
                if (i9 < 0) {
                    pageRefreshLayout.m(0, iE, pageRefreshLayout.f4852z, pageRefreshLayout.f4815f);
                    return;
                } else {
                    pageRefreshLayout.f4853z0.C(0, false);
                    pageRefreshLayout.f4853z0.G(M8.b.None);
                    return;
                }
            }
            ValueAnimator valueAnimatorM = pageRefreshLayout.m(0, iE, pageRefreshLayout.f4852z, pageRefreshLayout.f4815f);
            R8.a aVarE = pageRefreshLayout.f4796O ? pageRefreshLayout.f4847w0.e(pageRefreshLayout.f4807b) : null;
            if (valueAnimatorM == null || aVarE == null) {
                return;
            }
            valueAnimatorM.addUpdateListener(aVarE);
        }
    }
}
