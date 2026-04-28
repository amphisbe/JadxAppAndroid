package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.shortsky.common.view.slider.SliderTouchAreaView;
import com.example.shortsky.modules.drama.custom.CustomCollectView;
import com.example.shortsky.modules.drama.custom.CustomPSErrorView;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import com.litao.slider.NiftySlider;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class L1 extends K1 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final SparseIntArray f10851G;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final FrameLayout f10852D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f10853E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f10854F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10851G = sparseIntArray;
        sparseIntArray.put(R.id.sliderTouchView, 3);
        sparseIntArray.put(R.id.controlFl, 4);
        sparseIntArray.put(R.id.controlLayout, 5);
        sparseIntArray.put(R.id.indexTv, 6);
        sparseIntArray.put(R.id.info, 7);
        sparseIntArray.put(R.id.total, 8);
        sparseIntArray.put(R.id.slider, 9);
        sparseIntArray.put(R.id.collectView, 10);
        sparseIntArray.put(R.id.share, 11);
        sparseIntArray.put(R.id.sliderText, 12);
        sparseIntArray.put(R.id.errorView, 13);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public L1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 14, f10851G);
        super(view, (CustomCollectView) objArrF[10], (FrameLayout) objArrF[4], (FrameLayout) objArrF[5], (CustomPSErrorView) objArrF[13], (TextView) objArrF[6], (LinearLayout) objArrF[7], (LinearLayout) objArrF[11], (NiftySlider) objArrF[9], (ShapeTextView) objArrF[12], (SliderTouchAreaView) objArrF[3], (TextView) objArrF[1], (TextView) objArrF[8]);
        this.f10854F = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f10852D = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArrF[2];
        this.f10853E = textView;
        textView.setTag(null);
        this.f10829B.setTag(null);
        v(view);
        synchronized (this) {
            this.f10854F = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10854F;
            this.f10854F = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.H(this.f10853E);
            com.bumptech.glide.e.I(this.f10853E, "share");
            com.bumptech.glide.e.H(this.f10829B);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10854F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        return false;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        return true;
    }
}
