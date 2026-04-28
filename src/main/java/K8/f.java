package K8;

import android.view.View;
import android.view.animation.AnimationUtils;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4764c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4765d = AnimationUtils.currentAnimationTimeMillis();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f4766e;

    public f(h hVar, float f5) {
        this.f4766e = hVar;
        this.f4763b = f5;
        this.f4762a = hVar.f4807b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f4766e;
        if (hVar.f4790J0 != this || hVar.f4773A0.f5806f) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        long j = jCurrentAnimationTimeMillis - this.f4765d;
        float fPow = (float) (Math.pow(0.98f, (jCurrentAnimationTimeMillis - this.f4764c) / (1000.0f / 10)) * ((double) this.f4763b));
        this.f4763b = fPow;
        float f5 = ((j * 1.0f) / 1000.0f) * fPow;
        if (Math.abs(f5) <= 1.0f) {
            hVar.f4790J0 = null;
            return;
        }
        this.f4765d = jCurrentAnimationTimeMillis;
        int i7 = (int) (this.f4762a + f5);
        this.f4762a = i7;
        if (hVar.f4807b * i7 > 0) {
            hVar.f4853z0.C(i7, true);
            hVar.f4851y0.postDelayed(this, 10);
            return;
        }
        hVar.f4790J0 = null;
        hVar.f4853z0.C(0, true);
        View view = hVar.f4847w0.f7069c;
        int i9 = (int) (-this.f4763b);
        float f10 = Q8.b.f6751a;
        if (view instanceof ScrollView) {
            ((ScrollView) view).fling(i9);
        } else if (view instanceof AbsListView) {
            ((AbsListView) view).fling(i9);
        } else if (view instanceof WebView) {
            ((WebView) view).flingScroll(0, i9);
        } else if (view instanceof NestedScrollView) {
            ((NestedScrollView) view).k(i9);
        } else if (view instanceof RecyclerView) {
            ((RecyclerView) view).fling(0, i9);
        }
        if (!hVar.f4785G0 || f5 <= 0.0f) {
            return;
        }
        hVar.f4785G0 = false;
    }
}
