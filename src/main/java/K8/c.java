package K8;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import com.drake.brv.PageRefreshLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4748a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f4751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PageRefreshLayout f4752e;

    public c(PageRefreshLayout pageRefreshLayout, int i7, boolean z3, boolean z7) {
        this.f4752e = pageRefreshLayout;
        this.f4749b = i7;
        this.f4750c = z3;
        this.f4751d = z7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7 = this.f4748a;
        PageRefreshLayout pageRefreshLayout = this.f4752e;
        boolean z3 = this.f4750c;
        if (i7 != 0) {
            int iE = pageRefreshLayout.f4845v0.e(pageRefreshLayout, this.f4751d);
            if (iE < Integer.MAX_VALUE) {
                boolean z7 = z3 && pageRefreshLayout.H && pageRefreshLayout.f4807b < 0 && pageRefreshLayout.f4847w0.a();
                int i9 = pageRefreshLayout.f4807b;
                int iMax = i9 - (z7 ? Math.max(i9, -pageRefreshLayout.l0) : 0);
                if (pageRefreshLayout.f4828n || pageRefreshLayout.f4816f0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (pageRefreshLayout.f4828n) {
                        float f5 = pageRefreshLayout.k;
                        pageRefreshLayout.f4821i = f5;
                        pageRefreshLayout.f4811d = pageRefreshLayout.f4807b - iMax;
                        pageRefreshLayout.f4828n = false;
                        float f10 = pageRefreshLayout.f4784G ? iMax : 0;
                        super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, pageRefreshLayout.j, f5 + f10 + (pageRefreshLayout.f4805a * 2), 0));
                        super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, pageRefreshLayout.j, pageRefreshLayout.k + f10, 0));
                    }
                    if (pageRefreshLayout.f4816f0) {
                        pageRefreshLayout.f4814e0 = 0;
                        super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, pageRefreshLayout.j, pageRefreshLayout.k, 0));
                        pageRefreshLayout.f4816f0 = false;
                        pageRefreshLayout.f4811d = 0;
                    }
                }
                pageRefreshLayout.f4851y0.postDelayed(new J.a(iMax, 1, this), pageRefreshLayout.f4807b < 0 ? iE : 0L);
                return;
            }
            return;
        }
        M8.b bVar = pageRefreshLayout.f4773A0;
        M8.b bVar2 = M8.b.None;
        if (bVar == bVar2 && pageRefreshLayout.f4775B0 == M8.b.Loading) {
            pageRefreshLayout.f4775B0 = bVar2;
        } else {
            ValueAnimator valueAnimator = pageRefreshLayout.f4792K0;
            if (valueAnimator != null && ((bVar.f5804d || bVar == M8.b.LoadReleased) && bVar.f5802b)) {
                valueAnimator.setDuration(0L);
                pageRefreshLayout.f4792K0.cancel();
                pageRefreshLayout.f4792K0 = null;
                if (pageRefreshLayout.f4853z0.h(0) == null) {
                    pageRefreshLayout.v(bVar2);
                } else {
                    pageRefreshLayout.v(M8.b.PullUpCanceled);
                }
            } else if (bVar == M8.b.Loading && pageRefreshLayout.f4845v0 != null && pageRefreshLayout.f4847w0 != null) {
                this.f4748a = i7 + 1;
                pageRefreshLayout.f4851y0.postDelayed(this, this.f4749b);
                pageRefreshLayout.v(M8.b.LoadFinish);
                return;
            }
        }
        if (z3) {
            pageRefreshLayout.H(true);
        }
    }
}
